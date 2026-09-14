package com.example.zongapp.data.models

data class DevicePackage(
    val id: Int,
    val title: String,
    val code: String,
    val desc: String ? = null
) {
    constructor(
        id: Int,
        title: String,
        code: String,
    ) : this(
        id = id,
        title = title,
        code = code,
        desc = null
    )
}
