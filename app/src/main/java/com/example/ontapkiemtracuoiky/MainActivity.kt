package com.example.ontapkiemtracuoiky

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.ontapkiemtracuoiky.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var adapter : DonHangAdapter
    private lateinit var binding: ActivityMainBinding
    private var danhSachDon = mutableListOf<DonHang>()
    private var Stt = 0

    private fun them_2313(){
        with(binding){
            val tenKhach = edtTenKhach.text.toString().chuanHoaTen_2313()
            val soLuong = edtSoLuong.text.toString().chuanHoaTen_2313().toIntOrNull()

            if (tenKhach.length !in 2..40){
                edtTenKhach.error = "ko hop le 2-40 ki tu"
                edtTenKhach.requestFocus()
                return
            }

            if(soLuong == null || soLuong !in 1..9){
                edtSoLuong.error = "So luong ko hop le 1-9"
                edtSoLuong.requestFocus()
                return
            }
            Stt++
            val maMoi = QuyTacDon_2313.taoMaPhieu_2313(Stt)
            val phanLoai = QuyTacDon_2313.nhomPhanLoai(soLuong)
            val tenVietTat = tenKhach.tenVietTat_2313()

            val DonMoi = DonHang(maMoi,tenKhach,
                soLuong, tenVietTat, phanLoai)

            danhSachDon.add(DonMoi)

            adapter.notifyItemInserted(danhSachDon.size -1)
        }

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = DonHangAdapter(danhSachDon){
            maQuay ->
            Toast.makeText(this,"Da chon ${maQuay}", Toast.LENGTH_SHORT).show()
        }

        binding.rvChon.layoutManager = LinearLayoutManager(this)
        binding.rvChon.adapter = adapter

        binding.btnThem.setOnClickListener {
            them_2313()
        }

    }
}
