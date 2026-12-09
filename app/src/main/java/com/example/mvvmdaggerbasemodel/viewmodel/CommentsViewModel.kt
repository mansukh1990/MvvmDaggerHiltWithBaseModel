package com.example.mvvmdaggerbasemodel.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.mvvmdaggerbasemodel.BaseApplication
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.db.dao.CommentDao
import com.example.mvvmdaggerbasemodel.db.entity.CommentEntity
import com.example.mvvmdaggerbasemodel.db.entity.toComment
import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.Resource
import com.example.mvvmdaggerbasemodel.ui.base.BaseViewModel
import com.example.mvvmdaggerbasemodel.usecase.CommentsRequest
import com.example.mvvmdaggerbasemodel.usecase.GetCommentsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CommentsViewModel @Inject constructor(
    private val getCommentsUseCase: GetCommentsUseCase,
    private val commentDao: CommentDao
) : BaseViewModel() {

    private val _comments = MutableStateFlow<Resource<ApiResp<CommentsResponse?>>>(Resource.Empty())
    val comments: StateFlow<Resource<ApiResp<CommentsResponse?>>> = _comments.asStateFlow()

    fun getComments(limit: Int = 0, skip: Int = 0) {
        viewModelScope.launch {
            if (checkNetworkAvailability()) {
                try {
                    getCommentsUseCase.execute(CommentsRequest(limit, skip)).collect { response ->
                        _comments.value = response
                    }
                } catch (e: Exception) {
                    _comments.value = Resource.DataError(message = getErrorMessage(e))
                }
            } else {
                try {
                    val cachedEntities = commentDao.getAllComments()
                    if (cachedEntities.isNotEmpty()) {
                        val cachedComments = cachedEntities.map { it.toComment() }
                        val cachedResponse = CommentsResponse(
                            comments = cachedComments,
                            total = cachedComments.size.toString()
                        )
                        _comments.value = Resource.Success(
                            data = ApiResp(responseCode = 200, data = cachedResponse)
                        )
                    } else {
                        _comments.value = Resource.DataError(
                            message = BaseApplication.applicationContext().getString(R.string.network_error)
                        )
                    }
                } catch (dbEx: Exception) {
                    _comments.value = Resource.DataError(message = getErrorMessage(dbEx))
                }
            }
        }
    }

    fun insertComment(entity: CommentEntity, onComplete: () -> Unit) {
        viewModelScope.launch {
            commentDao.insertComment(entity)
            onComplete()
        }
    }

    fun updateComment(entity: CommentEntity, onComplete: () -> Unit) {
        viewModelScope.launch {
            commentDao.updateComment(entity)
            onComplete()
        }
    }

    fun deleteComment(entity: CommentEntity, onComplete: () -> Unit) {
        viewModelScope.launch {
            commentDao.deleteComment(entity)
            onComplete()
        }
    }
}
