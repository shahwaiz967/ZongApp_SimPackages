package com.example.zongapp.data.repo

import com.example.zongapp.data.models.DataUsage
import java.text.SimpleDateFormat
import java.util.*

class DataUsageRepo {
    fun getDataUsageList(): List<DataUsage> {

        val dataList = mutableListOf<DataUsage>()
        val calendar = Calendar.getInstance()
        val sdf = SimpleDateFormat("MMM dd,yyyy", Locale.getDefault())

        for (i in 0 until 60) {
            val date = sdf.format(calendar.time)
            dataList.add(
                DataUsage(
                    date = date,
                    mobileData = (100..500).random(),
                    wifiData = (500..2000).random()
                )
            )
            calendar.add(Calendar.DAY_OF_YEAR, -1)
        }
        return dataList
    }

    fun getLast30DaysUsage(): List<DataUsage>{
        val allData = getDataUsageList()
        val sdf = SimpleDateFormat("MMM dd,yyyy", Locale.getDefault())
        val thirtyDaysAgo = Calendar.getInstance().apply {
            add(Calendar.DAY_OF_YEAR, -30)
        }.time
        return allData.filter {
            try {
                val itemDate = sdf.parse(it.date)
                itemDate != null && itemDate.after(thirtyDaysAgo)
            } catch (_: Exception) {
                false
            }
        }
    }

}
