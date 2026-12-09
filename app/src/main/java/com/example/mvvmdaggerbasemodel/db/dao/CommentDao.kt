package com.example.mvvmdaggerbasemodel.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.mvvmdaggerbasemodel.db.entity.CommentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CommentDao {

    @Query("SELECT * FROM comments")
    fun getAllCommentsFlow(): Flow<List<CommentEntity>>

    @Query("SELECT * FROM comments")
    suspend fun getAllComments(): List<CommentEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComments(comments: List<CommentEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertComment(comment: CommentEntity)

    @Update
    suspend fun updateComment(comment: CommentEntity)

    @Delete
    suspend fun deleteComment(comment: CommentEntity)

    @Query("DELETE FROM comments WHERE id = :commentId")
    suspend fun deleteCommentById(commentId: String)

    @Query("SELECT * FROM comments WHERE userFullName LIKE '%' || :query || '%'")
    suspend fun searchCommentsByFullName(query: String): List<CommentEntity>

    @Query("SELECT * FROM comments WHERE userFullName LIKE '%' || :query || '%'")
    fun searchCommentsByFullNameFlow(query: String): Flow<List<CommentEntity>>

    @Query("DELETE FROM comments")
    suspend fun clearComments()
}
