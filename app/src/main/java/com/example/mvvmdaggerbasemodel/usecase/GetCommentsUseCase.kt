package com.example.mvvmdaggerbasemodel.usecase

import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.ApiService
import com.example.mvvmdaggerbasemodel.network.Resource
import com.example.mvvmdaggerbasemodel.network.ResponseCode
import com.example.mvvmdaggerbasemodel.ui.base.BaseUseCase
import com.example.mvvmdaggerbasemodel.utils.ApiConstants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCommentsUseCase @Inject constructor(
    private val apiService: ApiService
) : BaseUseCase<Unit, CommentsResponse>() {

    override suspend fun execute(request: Unit): Flow<Resource<ApiResp<CommentsResponse?>>> = flow {
        try {
            emit(Resource.Loading())
            val response = apiService.getComments()
            if (response.isSuccessful && response.body() != null) {
                val apiResp: ApiResp<CommentsResponse?> = ApiResp(
                    responseCode = ResponseCode.SUCCESS_CODE,
                    data = response.body()
                )
                emit(Resource.Success(data = apiResp))
            } else {
                val apiResp = ApiResp<CommentsResponse?>(
                    responseCode = ResponseCode.ERROR_CODE,
                    response = response.message()
                )
                if (apiResp.options?.validation?.isNotEmpty() == true && apiResp.responseCode == ResponseCode.ERROR_CODE) {
                    apiResp.response = apiResp.getAPIValidation()
                }
                emit(Resource.DataError(data = apiResp, message = apiResp.response))
            }
        } catch (e: Exception) {
            val message = getErrorMessage(
                throwable = e,
                apiService = apiService,
                apiName = "${ApiConstants.BASE_URL}${ApiConstants.COMMENTS}"
            )
            emit(Resource.DataError(message = message))
        }
    }
}
