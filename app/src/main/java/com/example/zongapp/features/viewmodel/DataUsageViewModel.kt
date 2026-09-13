package com.example.zongapp.features.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.zongapp.data.models.DataUsage
import com.example.zongapp.data.repo.DataUsageRepo

class DataUsageViewModel(
    private val dataUsageRepo: DataUsageRepo
) : ViewModel() {

    private val _dataUsage = MutableLiveData<List<DataUsage>>()
    val dataUsage: LiveData<List<DataUsage>> get() = _dataUsage

    fun fetchDataUsage() {
        _dataUsage.value = dataUsageRepo.getLast30DaysUsage()
    }
}
