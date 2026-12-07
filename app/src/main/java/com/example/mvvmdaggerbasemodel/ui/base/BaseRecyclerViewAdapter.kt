package com.example.mvvmdaggerbasemodel.ui.base

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.recyclerview.widget.RecyclerView

abstract class BaseRecyclerViewAdapter<T, VDB : ViewDataBinding>(private var items: ArrayList<T>) :
    RecyclerView.Adapter<BaseRecyclerViewAdapter.BaseViewHolder<VDB>>() {

    fun addItems(items: List<T>) {
        this.items.addAll(items)
        notifyDataSetChanged()

    }

    var itemClickListener: ((view: View, item: T, position: Int) -> Unit)? = null

    abstract fun getLayout(): Int

    override fun getItemCount(): Int = items.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BaseViewHolder<VDB> {
        val binding = DataBindingUtil.inflate<VDB>(
            LayoutInflater.from(parent.context), getLayout(), parent, false
        )
        return BaseViewHolder(binding)
    }

    class BaseViewHolder<VDB : ViewDataBinding>(val binding: VDB) :
        RecyclerView.ViewHolder(binding.root)
}