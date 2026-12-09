package com.example.mvvmdaggerbasemodel.ui.fragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.os.BundleCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.mvvmdaggerbasemodel.databinding.FragmentEditCommentBinding
import com.example.mvvmdaggerbasemodel.db.entity.CommentEntity
import com.example.mvvmdaggerbasemodel.model.response.Comment
import com.example.mvvmdaggerbasemodel.ui.base.BaseActivity
import com.example.mvvmdaggerbasemodel.ui.base.BaseFragment
import com.example.mvvmdaggerbasemodel.utils.Utils.showToast
import com.example.mvvmdaggerbasemodel.viewmodel.CommentsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditCommentFragment : BaseFragment<FragmentEditCommentBinding, CommentsViewModel>() {

    override fun provideViewModel() = viewModels<CommentsViewModel>().value

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentEditCommentBinding
        get() = FragmentEditCommentBinding::inflate

    private var originalComment: Comment? = null

    override fun setupView(binding: FragmentEditCommentBinding) {
        originalComment = arguments?.let {
            BundleCompat.getParcelable(it, "comment", Comment::class.java)
        }

        originalComment?.let {
            binding.editNoteTitle.setText(it.user?.fullName ?: "")
            binding.editNoteDesc.setText(it.body ?: "")
        }

        binding.editNoteFab.setOnClickListener {
            checkForChangesAndSave()
        }

        (requireActivity() as? BaseActivity<*, *>)?.showDeleteAction(true) {
            deleteComment()
        }
    }

    private fun checkForChangesAndSave() {
        val newTitle = binding.editNoteTitle.text.toString().trim()
        val newDesc = binding.editNoteDesc.text.toString().trim()

        val oldTitle = originalComment?.user?.fullName ?: ""
        val oldDesc = originalComment?.body ?: ""

        if (newTitle == oldTitle && newDesc == oldDesc) {
            findNavController().navigateUp()
            return
        }

        if (newTitle.isEmpty() || newDesc.isEmpty()) {
            requireActivity().showToast("Title and Description cannot be empty")
            return
        }

        val updatedEntity = CommentEntity(
            id = originalComment?.id ?: System.currentTimeMillis().toString(),
            postId = originalComment?.postId,
            body = newDesc,
            userId = originalComment?.user?.id,
            userFullName = newTitle,
            username = originalComment?.user?.username,
            likes = originalComment?.likes
        )

        viewModel.updateComment(updatedEntity) {
            requireActivity().showToast("Comment updated successfully")
            findNavController().navigateUp()
        }
    }

    private fun deleteComment() {
        originalComment?.let { comment ->
            val entity = CommentEntity(
                id = comment.id ?: "",
                postId = comment.postId,
                body = comment.body,
                userId = comment.user?.id,
                userFullName = comment.user?.fullName,
                username = comment.user?.username,
                likes = comment.likes
            )
            viewModel.deleteComment(entity) {
                requireActivity().showToast("Comment deleted successfully")
                findNavController().navigateUp()
            }
        }
    }

    override fun onDestroyView() {
        (requireActivity() as? BaseActivity<*, *>)?.showDeleteAction(false)
        super.onDestroyView()
    }

    override fun setonClickListener() {
    }

    override fun observeViewModel() {
    }
}
