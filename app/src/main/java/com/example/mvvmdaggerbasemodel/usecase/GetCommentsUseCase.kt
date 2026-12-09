package com.example.mvvmdaggerbasemodel.usecase

import com.example.mvvmdaggerbasemodel.db.dao.CommentDao
import com.example.mvvmdaggerbasemodel.db.entity.toComment
import com.example.mvvmdaggerbasemodel.db.entity.toEntity
import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.ApiService
import com.example.mvvmdaggerbasemodel.network.Resource
import com.example.mvvmdaggerbasemodel.network.ResponseCode
import com.example.mvvmdaggerbasemodel.ui.base.BaseUseCase
import com.example.mvvmdaggerbasemodel.utils.ApiConstants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.FlowCollector
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

data class CommentsRequest(
    val limit: Int = 0,
    val skip: Int = 0
)

class GetCommentsUseCase @Inject constructor(
    private val apiService: ApiService,
    private val commentDao: CommentDao
) : BaseUseCase<CommentsRequest, CommentsResponse>() {

    override suspend fun execute(request: CommentsRequest): Flow<Resource<ApiResp<CommentsResponse?>>> = flow {
        emit(Resource.Loading())
        try {
            val response = apiService.getComments(request.limit, request.skip)
            if (response.isSuccessful && response.body() != null) {
                val responseBody = response.body()

                responseBody?.comments?.let { commentsList ->
                    val entities = commentsList.mapNotNull { it.toEntity() }
                    if (entities.isNotEmpty() && request.skip == 0) {
                        commentDao.clearComments()
                        commentDao.insertComments(entities)
                    } else if (entities.isNotEmpty()) {
                        commentDao.insertComments(entities)
                    }
                }

                val apiResp: ApiResp<CommentsResponse?> = ApiResp(
                    responseCode = ResponseCode.SUCCESS_CODE,
                    data = responseBody
                )
                emit(Resource.Success(data = apiResp))
            } else {
                fetchFromRoomOrError(response.message())
            }
        } catch (e: Exception) {
            val message = getErrorMessage(
                throwable = e,
                apiService = apiService,
                apiName = "${ApiConstants.BASE_URL}${ApiConstants.COMMENTS}"
            )
            fetchFromRoomOrError(message)
        }
    }

    private suspend fun FlowCollector<Resource<ApiResp<CommentsResponse?>>>.fetchFromRoomOrError(
        errorMessage: String
    ) {
        val cachedEntities = commentDao.getAllComments()
        if (cachedEntities.isNotEmpty()) {
            val cachedComments = cachedEntities.map { it.toComment() }
            val cachedResponse = CommentsResponse(
                comments = cachedComments,
                total = cachedComments.size.toString()
            )
            val apiResp = ApiResp<CommentsResponse?>(
                responseCode = ResponseCode.SUCCESS_CODE,
                data = cachedResponse
            )
            emit(Resource.Success(data = apiResp))
        } else {
            emit(Resource.DataError(message = errorMessage))
        }
    }
}
