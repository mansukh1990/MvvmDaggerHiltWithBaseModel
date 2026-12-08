package com.example.mvvmdaggerbasemodel.ui.fragment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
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
    }

    override fun observeViewModel() {
        observeStateFlow(viewModel.comments, ::handleCommentsResponse)
    }

    private fun handleCommentsResponse(status: Resource<ApiResp<CommentsResponse?>>) {
        when (status) {
            is Resource.Loading -> {
                showProgressDialog("Loading comments...")
            }

            is Resource.Success -> {
                dismissProgressDialog()

                val commentList = status.data?.data?.comments
                if (!commentList.isNullOrEmpty()) {
                    binding.homeRecyclerView.visibility = View.VISIBLE
                    binding.emptyNotesImage.visibility = View.GONE

                    commentsAdapter = CommentsAdapter(ArrayList(commentList))
                    binding.homeRecyclerView.layoutManager = LinearLayoutManager(requireContext())
                    binding.homeRecyclerView.adapter = commentsAdapter

                    commentsAdapter.itemClickListener = { view, item, _ ->

                    }
                } else {
                    binding.homeRecyclerView.visibility = View.GONE
                    binding.emptyNotesImage.visibility = View.VISIBLE
                }
            }

            is Resource.DataError -> {
                dismissProgressDialog()
                binding.homeRecyclerView.visibility = View.GONE
                binding.emptyNotesImage.visibility = View.VISIBLE
                requireActivity().showToast(status.message.toString())
            }

            is Resource.Empty -> {
                dismissProgressDialog()
                binding.homeRecyclerView.visibility = View.GONE
                binding.emptyNotesImage.visibility = View.VISIBLE
            }
        }
    }

    override fun setonClickListener() {

    }
}
