package com.example.mvvmdaggerbasemodel.ui.activity

import androidx.activity.viewModels
import com.example.mvvmdaggerbasemodel.R
import com.example.mvvmdaggerbasemodel.databinding.ActivityMainBinding
import com.example.mvvmdaggerbasemodel.ui.base.BaseActivity
import com.example.mvvmdaggerbasemodel.ui.fragment.HomeFragment
import com.example.mvvmdaggerbasemodel.utils.Constant
import com.example.mvvmdaggerbasemodel.viewmodel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : BaseActivity<ActivityMainBinding, MainViewModel>() {

    override fun provideViewModel() = viewModels<MainViewModel>().value

    override fun bindingInflater(): ActivityMainBinding =
        ActivityMainBinding.inflate(layoutInflater)


    override fun setupView(binding: ActivityMainBinding) {
      //  addFragment(HomeFragment(), getString(R.string.home_fragment_tag))
        setToolbar()
        updateToolbarIcon(Constant.ICON_MENU)
        setToolbarTitle(getString(R.string.home_fragment_tag))

    }

    override fun setonClickListener() {

    }

}
