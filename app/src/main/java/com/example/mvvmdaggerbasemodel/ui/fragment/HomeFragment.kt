package com.example.mvvmdaggerbasemodel.ui.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.databinding.FragmentHomeBinding
import com.example.mvvmdaggerbasemodel.model.response.CommentsResponse
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.Resource
import com.example.mvvmdaggerbasemodel.ui.adapter.CommentsAdapter
import com.example.mvvmdaggerbasemodel.ui.base.BaseFragment
import com.example.mvvmdaggerbasemodel.utils.Utils.showToast
import com.example.mvvmdaggerbasemodel.utils.observeStateFlow
import com.example.mvvmdaggerbasemodel.viewmodel.CommentsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding, CommentsViewModel>() {

    override fun provideViewModel() = viewModels<CommentsViewModel>().value

    private lateinit var commentsAdapter: CommentsAdapter

    override val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> FragmentHomeBinding
        get() = FragmentHomeBinding::inflate

    override fun setupView(binding: FragmentHomeBinding) {
        viewModel.getComments()
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.getComments()
        }
        binding.addNoteFab.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_addCommentFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getComments()
    }

    override fun observeViewModel() {
        observeStateFlow(viewModel.comments, ::handleCommentsResponse)
    }

    private fun handleCommentsResponse(status: Resource<ApiResp<CommentsResponse?>>) {
        when (status) {
            is Resource.Loading -> {
                if (!binding.swipeRefreshLayout.isRefreshing) {
                    showProgressDialog("Loading comments...")
                }
            }

            is Resource.Success -> {
                dismissProgressDialog()
                binding.swipeRefreshLayout.isRefreshing = false

                val commentList = status.data?.data?.comments
                if (!commentList.isNullOrEmpty()) {
                    binding.homeRecyclerView.visibility = View.VISIBLE
                    binding.emptyNotesImage.visibility = View.GONE

                    commentsAdapter = CommentsAdapter(ArrayList(commentList)) { item ->
                        val bundle = Bundle().apply {
                            putParcelable("comment", item)
                        }
                        findNavController().navigate(R.id.action_homeFragment_to_editCommentFragment, bundle)
                    }
                    binding.homeRecyclerView.layoutManager = LinearLayoutManager(requireContext())
                    binding.homeRecyclerView.adapter = commentsAdapter
                } else {
                    binding.homeRecyclerView.visibility = View.GONE
                    binding.emptyNotesImage.visibility = View.VISIBLE
                }
            }

            is Resource.DataError -> {
                dismissProgressDialog()
                binding.swipeRefreshLayout.isRefreshing = false
                binding.homeRecyclerView.visibility = View.GONE
                binding.emptyNotesImage.visibility = View.VISIBLE
                requireActivity().showToast(status.message.toString())
            }

            is Resource.Empty -> {
                dismissProgressDialog()
                binding.swipeRefreshLayout.isRefreshing = false
                binding.homeRecyclerView.visibility = View.GONE
                binding.emptyNotesImage.visibility = View.VISIBLE
            }
        }
    }

    override fun setonClickListener() {

    }
}
