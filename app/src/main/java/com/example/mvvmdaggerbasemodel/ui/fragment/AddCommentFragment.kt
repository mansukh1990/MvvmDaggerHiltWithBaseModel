package com.example.mvvmdaggerbasemodel.ui.fragment

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.example.mvvmdaggerbasemodel.databinding.FragmentAddCommentBinding
import com.example.mvvmdaggerbasemodel.ui.base.BaseFragment
import com.example.mvvmdaggerbasemodel.viewmodel.CommentsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AddCommentFragment : BaseFragment<FragmentAddCommentBinding, CommentsViewModel>() {

    override fun provideViewModel() = viewModels<CommentsViewModel>().value

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentAddCommentBinding
        get() = FragmentAddCommentBinding::inflate

    override fun setupView(binding: FragmentAddCommentBinding) {
    }

    override fun setonClickListener() {
    }

    override fun observeViewModel() {
    }
}