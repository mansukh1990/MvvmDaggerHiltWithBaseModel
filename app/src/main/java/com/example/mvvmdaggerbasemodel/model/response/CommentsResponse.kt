package com.example.mvvmdaggerbasemodel.model.response

import com.google.gson.annotations.SerializedName

data class CommentsResponse(
    @SerializedName("total")
    val total: String,
    @SerializedName("comments")
    val comments: List<Comment>,
    @SerializedName("limit")
    val limit: String,
    @SerializedName("skip")
    val skip: String
)

data class Comment(
    @SerializedName("id")
    val id: String,
    @SerializedName("postID")
    val postID: String,
    @SerializedName("body")
    val body: String,
    @SerializedName("user")
    val user: User,
    @SerializedName("likes")
    val likes: String
)

data class User(
    @SerializedName("fullName")
    val fullName: String,
    @SerializedName("id")
    val id: String,
    @SerializedName("username")
    val username: String
)
