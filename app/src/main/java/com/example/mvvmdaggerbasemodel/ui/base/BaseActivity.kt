package com.example.mvvmdaggerbasemodel.ui.base

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.viewbinding.ViewBinding
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.utils.Constant
import com.example.mvvmdaggerbasemodel.utils.sharedpref.SharedPreferencesHelper
import javax.inject.Inject

abstract class BaseActivity<VB : ViewBinding, VM : BaseViewModel> : AppCompatActivity() {

    protected lateinit var viewModel: VM

    private var _binding: VB? = null
    protected val binding: VB
        get() = _binding!!


    @Inject
    lateinit var sharedPreferences: SharedPreferencesHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        _binding = bindingInflater()
        setContentView(binding.root)
        viewModel = provideViewModel()

        setToolbar()
        setupView(binding)
        setonClickListener()

        supportFragmentManager.addOnBackStackChangedListener {
            if (supportFragmentManager.backStackEntryCount > 0) {
                updateToolbarIcon(Constant.ICON_BACK_ARROW)
            } else {
                updateToolbarIcon(Constant.ICON_MENU)
            }
        }
    }

    abstract fun bindingInflater(): VB
    abstract fun setupView(binding: VB)

    abstract fun provideViewModel(): VM

    abstract fun setonClickListener()


    fun addFragment(
        fragment: Fragment,
        fragmentTag: String,
    ) {
        supportFragmentManager
            .beginTransaction()
            .add(R.id.fragment_container, fragment, fragmentTag)
            .commit()

    }

    fun replaceFragment(
        fragment: Fragment,
        fragmentTag: String,
        backStackName: String?
    ) {
        supportFragmentManager
            .beginTransaction()
            .replace(R.id.fragment_container, fragment, fragmentTag)
            .addToBackStack(backStackName)
            .commit()

    }

    fun setToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        toolbar?.let {
            setSupportActionBar(it)
            supportActionBar?.setDisplayShowTitleEnabled(false)
            supportActionBar?.setDisplayHomeAsUpEnabled(false)
            it.navigationIcon = null
        }
    }

    fun setToolbarTitle(title: String) {
        val toolbarTitle = findViewById<TextView>(R.id.toolbarTitle)
        toolbarTitle?.text = title
    }

    fun showSaveAction(show: Boolean, onClick: () -> Unit = {}) {
        val ivSave = findViewById<ImageView>(R.id.ivSave)
        ivSave?.let {
            it.visibility = if (show) View.VISIBLE else View.GONE
            it.setOnClickListener { onClick() }
        }
    }

    fun showDeleteAction(show: Boolean, onClick: () -> Unit = {}) {
        val ivDelete = findViewById<ImageView>(R.id.ivDelete)
        ivDelete?.let {
            it.visibility = if (show) View.VISIBLE else View.GONE
            it.setOnClickListener { onClick() }
        }
    }

    fun updateToolbarIcon(icon: String, onMenuClick: (() -> Unit)? = null) {
        val ivNavIcon = findViewById<ImageView>(R.id.ivNavIcon) ?: return
        when (icon) {
            Constant.ICON_BACK_ARROW -> {
                ivNavIcon.setImageResource(R.drawable.baseline_arrow_back_24)
                ivNavIcon.setOnClickListener {
                    onBackPressedDispatcher.onBackPressed()
                }
            }

            Constant.ICON_MENU -> {
                ivNavIcon.setImageResource(R.drawable.ic_menu)
                ivNavIcon.setOnClickListener {
                    onMenuClick?.invoke()
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }
}
