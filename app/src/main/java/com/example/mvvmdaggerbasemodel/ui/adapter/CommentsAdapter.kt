package com.example.mvvmdaggerbasemodel.ui.adapter

import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.databinding.ItemCommentBinding
import com.example.mvvmdaggerbasemodel.model.response.Comment
import com.example.mvvmdaggerbasemodel.ui.base.BaseRecyclerViewAdapter

class CommentsAdapter(
    private val items: ArrayList<Comment>
) : BaseRecyclerViewAdapter<Comment, ItemCommentBinding>(items) {
    override fun getLayout() =
        R.layout.item_comment


    override fun onBindViewHolder(
        holder: BaseViewHolder<ItemCommentBinding>,
        position: Int
    ) {
        holder.binding.comment = items[position]
        holder.binding.txtComment.setOnClickListener {
            itemClickListener?.invoke(it, items[position], position)
        }
        holder.binding.root.setOnClickListener {
            itemClickListener?.invoke(it, items[position], position)
        }

    }
}