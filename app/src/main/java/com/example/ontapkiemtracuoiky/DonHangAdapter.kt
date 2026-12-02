package com.example.ontapkiemtracuoiky

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.ontapkiemtracuoiky.databinding.ItemDonHangBinding

class DonHangAdapter(
    private val danhSach : List<DonHang>,
    private val khiChon : (String) -> Unit
): RecyclerView.Adapter<DonHangAdapter.DonViewHolder>(){

    class DonViewHolder(
        val binding: ItemDonHangBinding
    ): RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DonViewHolder {
        val binding = ItemDonHangBinding.inflate(LayoutInflater.from(parent.context),
            parent,
            false)
        return DonViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return danhSach.size
    }

    override fun onBindViewHolder(holder: DonViewHolder, position: Int) {
        val don = danhSach[position]
        val tienGoc = don.soLuong_2313*10000

        holder.binding.txtMaquay.text = don.maQuay_2313
        holder.binding.txtTenKhach.text = don.tenKhach_2313
        holder.binding.txtSoLuong.text = "${don.soLuong_2313}"
        holder.binding.txtTienGoc.text = "${tienGoc}"

        holder.binding.root.setOnClickListener {
            khiChon(don.maQuay_2313)
        }
    }
}