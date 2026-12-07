package com.example.mvvmdaggerbasemodel.network

import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.utils.ApiConstants
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET(ApiConstants.COMMENTS)
    suspend fun getComments(): Response<CommentsResponse>
}