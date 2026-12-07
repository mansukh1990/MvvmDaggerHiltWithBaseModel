package com.example.mvvmdaggerbasemodel.ui.base

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.utils.sharedpref.SharedPreferencesHelper
import javax.inject.Inject

abstract class BaseFragment<VB : ViewBinding, VM : BaseViewModel> : Fragment() {

    protected lateinit var viewModel: VM

    private var _binding: VB? = null
    protected val binding: VB
        get() = _binding!!

    abstract fun provideViewModel(): VM

    private var progressDialog: Dialog? = null

    @Inject
    lateinit var sharedPreferences: SharedPreferencesHelper

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {
        _binding = bindingInflater(inflater, container,false)
        viewModel = provideViewModel()
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupView(binding)
        setonClickListener()
        observeViewModel()
    }

    //abstract fun bindingInflater(inflater: LayoutInflater, container: ViewGroup?): VB

     abstract val bindingInflater: (LayoutInflater, ViewGroup?, Boolean) -> VB
    abstract fun setupView(binding: VB)
    abstract fun setonClickListener()

    abstract fun observeViewModel()

    open fun observer() {}

    override fun onDestroyView() {
        dismissProgressDialog()
        _binding = null
        super.onDestroyView()
    }

    fun showProgressDialog(message: String = "Loading...") {
        if (progressDialog?.isShowing == true) return
        val context = context ?: return
        progressDialog = Dialog(context).apply {
            setContentView(R.layout.dialog_progress)
            window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
            setCancelable(false)
            setCanceledOnTouchOutside(false)
            findViewById<TextView>(R.id.tvProgressMessage)?.text = message
            show()
        }
    }

    fun dismissProgressDialog() {
        if (progressDialog?.isShowing == true) {
            progressDialog?.dismiss()
        }
        progressDialog = null
    }
}
