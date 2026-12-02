package com.example.ontapkiemtracuoiky

object QuyTacDon_2313{

    fun taoMaPhieu_2313(Stt : Int) : String {
        return "D${Stt}"
    }

    fun nhomPhanLoai(soLuong : Int) : String {
        return when(soLuong){
            in 1..3 -> "it"
            in 3..6 -> "vua"
            in 7..9 -> "nhieu"
            else -> "khong hop le"
        }
    }
}