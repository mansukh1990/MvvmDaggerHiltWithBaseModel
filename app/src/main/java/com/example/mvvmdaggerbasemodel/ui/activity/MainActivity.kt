package com.example.mvvmdaggerbasemodel.ui.activity

import androidx.activity.viewModels
import androidx.navigation.fragment.NavHostFragment
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.databinding.ActivityMainBinding
import com.example.mvvmdaggerbasemodel.ui.base.BaseActivity
import com.example.mvvmdaggerbasemodel.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity<ActivityMainBinding, MainViewModel>() {

    override fun provideViewModel() = viewModels<MainViewModel>().value

    override fun bindingInflater(): ActivityMainBinding = ActivityMainBinding.inflate(layoutInflater)

    override fun setupView(binding: ActivityMainBinding) {

        val navHostFragment = supportFragmentManager.findFragmentById(R.id.fragment_container) as? NavHostFragment
        navHostFragment?.navController?.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.homeFragment -> setToolbarTitle("Home")
                R.id.addCommentFragment -> setToolbarTitle("Add Note")
                R.id.editCommentFragment -> setToolbarTitle("Edit Note")
            }
        }
    }

    override fun setonClickListener() {

    }
}
