package com.example.mvvmdaggerbasemodel.viewmodel

import androidx.lifecycle.viewModelScope
import com.example.mvvmdaggerbasemodel.BaseApplication
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.Resource
import com.example.mvvmdaggerbasemodel.ui.base.BaseViewModel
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
) : BaseViewModel() {

    private val _comments = MutableStateFlow<Resource<ApiResp<CommentsResponse?>>>(Resource.Empty())
    val comments: StateFlow<Resource<ApiResp<CommentsResponse?>>> = _comments.asStateFlow()

    fun getComments() {
        viewModelScope.launch {
            if (checkNetworkAvailability()) {
                try {
                    getCommentsUseCase.execute(Unit).collect { response ->
                        _comments.value = response
                    }
                } catch (e: Exception) {
                    _comments.value = Resource.DataError(message = getErrorMessage(e))
                }
            } else {
                _comments.value = Resource.DataError(
                    message = BaseApplication.applicationContext().getString(R.string.network_error)
                )
            }
        }
    }
}
