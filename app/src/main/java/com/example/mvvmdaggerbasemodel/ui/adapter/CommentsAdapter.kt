package com.example.mvvmdaggerbasemodel.ui.adapter

import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.databinding.ItemCommentBinding
import com.example.mvvmdaggerbasemodel.model.response.Comment
import com.example.mvvmdaggerbasemodel.ui.base.BaseRecyclerViewAdapter

class CommentsAdapter(
    private val items: ArrayList<Comment>,
    private val onItemClick: (Comment) -> Unit
) : BaseRecyclerViewAdapter<Comment, ItemCommentBinding>(items) {

    override fun getLayout() =
        R.layout.item_comment

    override fun onBindViewHolder(
        holder: BaseViewHolder<ItemCommentBinding>,
        position: Int
    ) {
        val item = items[position]
        holder.binding.noteTitle.text = item.user?.fullName ?: ""
        holder.binding.noteDesc.text = item.body ?: ""
        holder.binding.root.setOnClickListener {
            onItemClick(item)
        }
    }
}
