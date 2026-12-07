package com.example.mvvmdaggerbasemodel.utils

import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.Observer
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.mvvmdaggerbasemodel.network.ApiResp
import com.example.mvvmdaggerbasemodel.network.Resource
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.reflect.KFunction1

fun <T> LifecycleOwner.observe(liveData: LiveData<T>, action: (t: T) -> Unit) {
    liveData.observe(this) { it?.let { t -> action(t) } }
}

fun <T> LifecycleOwner.observeStateFlow(
    stateFlow: StateFlow<Resource<ApiResp<T?>>>,
    action: KFunction1<Resource<ApiResp<T?>>, Unit>
) {
    this.lifecycleScope.launch {
        this@observeStateFlow.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            stateFlow.collect {
                // No-op: We only need the onEach operator for the side effect
                action(it)
            }
        }
    }
}

fun <T> LifecycleOwner.observeFileStateFlow(
    stateFlow: MutableStateFlow<Resource<T?>>,
    action: KFunction1<Resource<T?>, Unit>
) {
    this.lifecycleScope.launch {
        this@observeFileStateFlow.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            stateFlow.collect {
                action(it)
            }
        }
    }
    /* this.lifecycleScope.launch {
         lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
             stateFlow.collect { resource ->
                 action(resource)
             }
         }
     }*/
}

fun <T> LifecycleOwner.observeStateFlowDataBase(
    stateFlow: MutableStateFlow<Resource<T>>,
    action: KFunction1<Resource<T>, Unit>
) {
    this.lifecycleScope.launch {
        this@observeStateFlowDataBase.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            stateFlow.collect {
                // No-op: We only need the onEach operator for the side effect
                action(it)
            }
        }
    }
}


fun <Any> LifecycleOwner.observeStateFlowValidation(
    stateFlow: MutableStateFlow<Resource<Any?>>,
    action: (t: Resource<Any?>) -> Unit
) {
    this.lifecycleScope.launch {
        this@observeStateFlowValidation.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            stateFlow.collect {
                // No-op: We only need the onEach operator for the side effect
                action(it)
            }
        }
    }
}


fun <T> LifecycleOwner.observeStateFlowWithoutCommonResp(
    stateFlow: MutableStateFlow<T>, action: (t: T) -> Unit
) {
    this.lifecycleScope.launch {
        this@observeStateFlowWithoutCommonResp.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            stateFlow.collect {
                // No-op: We only need the onEach operator for the side effect
                action(it)
            }
        }
    }
}

fun <T> LifecycleOwner.observeMutableLiveData(
    liveData: MutableLiveData<T>, action: KFunction1<T, Unit>
) {
    this.lifecycleScope.launch {
        this@observeMutableLiveData.lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            liveData.observe(this@observeMutableLiveData, Observer {
                action(it)
            })
        }
    }
}





