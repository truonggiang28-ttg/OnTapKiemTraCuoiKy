package com.example.ontapkiemtracuoiky

fun String.chuanHoaTen_2313() : String {
    return trim()
}

fun String.tenVietTat_2313() : String{
    return trim()
        .split(Regex("\\s+"))
        .filter { it.isNotEmpty() }.joinToString(""){
            it.first().uppercase()
        }
}