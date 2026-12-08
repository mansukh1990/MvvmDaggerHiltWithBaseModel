package com.example.mvvmdaggerbasemodel.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.mvvmdaggerbasemodel.model.response.Comment
import com.example.mvvmdaggerbasemodel.model.response.User

@Entity(tableName = "comments")
data class CommentEntity(
    @PrimaryKey
    val id: String,
    val postId: String? = null,
    val body: String? = null,
    val userId: String? = null,
    val userFullName: String? = null,
    val username: String? = null,
    val likes: String? = null
)

fun CommentEntity.toComment(): Comment {
    return Comment(
        id = id,
        postId = postId,
        body = body,
        user = User(
            id = userId,
            fullName = userFullName,
            username = username
        ),
        likes = likes
    )
}

fun Comment.toEntity(): CommentEntity? {
    val commentId = id ?: return null
    return CommentEntity(
        id = commentId,
        postId = postId,
        body = body,
        userId = user?.id,
        userFullName = user?.fullName,
        username = user?.username,
        likes = likes
    )
}
