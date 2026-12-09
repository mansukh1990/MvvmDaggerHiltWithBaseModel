package com.example.mvvmdaggerbasemodel.network

import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.utils.ApiConstants
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET(ApiConstants.COMMENTS)
    suspend fun getComments(
        @Query("limit") limit: Int = 0,
        @Query("skip") skip: Int = 0
    ): Response<CommentsResponse>
}
