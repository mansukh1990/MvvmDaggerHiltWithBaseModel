package com.example.mvvmdaggerbasemodel.model.response

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import kotlinx.serialization.Serializable

@Parcelize
@Serializable
data class CommentsResponse(
    @SerializedName("total")
    val total: String? = null,
    @SerializedName("comments")
    val comments: List<Comment>? = null,
    @SerializedName("limit")
    val limit: String? = null,
    @SerializedName("skip")
    val skip: String? = null
) : Parcelable

@Parcelize
@Serializable
data class Comment(
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("postId")
    val postId: String? = null,
    @SerializedName("body")
    val body: String? = null,
    @SerializedName("user")
    val user: User? = null,
    @SerializedName("likes")
    val likes: String? = null
) : Parcelable

@Parcelize
@Serializable
data class User(
    @SerializedName("fullName")
    val fullName: String? = null,
    @SerializedName("id")
    val id: String? = null,
    @SerializedName("username")
    val username: String? = null
) : Parcelable
