package com.example.mvvmdaggerbasemodel.ui.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.databinding.FragmentEditCommentBinding
import com.example.mvvmdaggerbasemodel.ui.base.BaseFragment
import com.example.mvvmdaggerbasemodel.viewmodel.CommentsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class EditCommentFragment : BaseFragment<FragmentEditCommentBinding, CommentsViewModel>() {

    override fun provideViewModel() = viewModels<CommentsViewModel>().value

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentEditCommentBinding
        get() = FragmentEditCommentBinding::inflate

    override fun setupView(binding: FragmentEditCommentBinding) {

    }

    override fun setonClickListener() {

    }

    override fun observeViewModel() {

    }

}