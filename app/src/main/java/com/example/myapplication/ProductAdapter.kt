package com.example.myapplication // 請保持你原本的套件名稱，不要刪掉這行

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R

class ProductAdapter(private val productList: MutableList<com.example.myapplication.Product>) :
    RecyclerView.Adapter<ProductAdapter.ViewHolder>() {

    // 這裡連接 XML 裡的元件
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvBookName: TextView = view.findViewById(R.id.tvBookName)
        val btnEdit: Button = view.findViewById(R.id.btnEdit)
        val btnDelete: Button = view.findViewById(R.id.btnDelete)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val product = productList[position]
        holder.tvBookName.text = product.name

        // ======= 【功能：刪除】 =======
        holder.btnDelete.setOnClickListener {
            val context = it.context
            AlertDialog.Builder(context)
                .setTitle("刪除確認")
                .setMessage("確定要刪除「${product.name}」嗎？")
                .setPositiveButton("確定") { _, _ ->
                    // 從清單移除資料
                    productList.removeAt(position)
                    // 通知畫面更新（會有刪除動畫）
                    notifyItemRemoved(position)
                    notifyItemRangeChanged(position, productList.size)
                }
                .setNegativeButton("取消", null)
                .show()
        }

        // ======= 【功能：修改】 =======
        holder.btnEdit.setOnClickListener {
            val context = it.context
            val input = EditText(context)
            input.setText(product.name) // 預設顯示原本的名字

            AlertDialog.Builder(context)
                .setTitle("修改商品名稱")
                .setView(input) // 在對話框內放入輸入框
                .setPositiveButton("儲存") { _, _ ->
                    val newName = input.text.toString()
                    if (newName.isNotEmpty()) {
                        // 更新資料
                        product.name = newName
                        // 通知這筆資料變更，重新刷新文字
                        notifyItemChanged(position)
                    }
                }
                .setNegativeButton("取消", null)
                .show()
        }
    }

    override fun getItemCount(): Int = productList.size
}