package com.example.mvvmdaggerbasemodel.ui.fragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.mvvmdaggerbasemodel.databinding.FragmentAddCommentBinding
import com.example.mvvmdaggerbasemodel.db.entity.CommentEntity
import com.example.mvvmdaggerbasemodel.ui.base.BaseActivity
import com.example.mvvmdaggerbasemodel.ui.base.BaseFragment
import com.example.mvvmdaggerbasemodel.utils.Utils.showToast
import com.example.mvvmdaggerbasemodel.viewmodel.CommentsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddCommentFragment : BaseFragment<FragmentAddCommentBinding, CommentsViewModel>() {

    override fun provideViewModel() = viewModels<CommentsViewModel>().value

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentAddCommentBinding
        get() = FragmentAddCommentBinding::inflate

    override fun setupView(binding: FragmentAddCommentBinding) {
        (requireActivity() as? BaseActivity<*, *>)?.showSaveAction(true) {
            val title = binding.addNoteTitle.text.toString().trim()
            val desc = binding.addNoteDesc.text.toString().trim()

            if (title.isEmpty() || desc.isEmpty()) {
                requireActivity().showToast("Title and Description cannot be empty")
                return@showSaveAction
            }

            val newComment = CommentEntity(
                id = System.currentTimeMillis().toString(),
                postId = "1",
                body = desc,
                userId = "1",
                userFullName = title,
                username = title,
                likes = "0"
            )

            viewModel.insertComment(newComment) {
                requireActivity().showToast("Comment saved successfully")
                findNavController().navigateUp()
            }
        }
    }

    override fun onDestroyView() {
        (requireActivity() as? BaseActivity<*, *>)?.showSaveAction(false)
        super.onDestroyView()
    }

    override fun setonClickListener() {
    }

    override fun observeViewModel() {
    }
}
