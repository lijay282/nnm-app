package com.example.myapplication // 保持你的套件名稱

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.Product
import com.example.myapplication.R
import com.google.android.material.tabs.TabLayout

class MainActivity : AppCompatActivity() {

    // 1. 準備原始總清單 (所有的書都在這裡)
    private val allProducts = mutableListOf(
        Product("深入淺出 Kotlin", false),
        Product("Android 實戰開發", false),
        Product("已售出的二手書", true),
        _root_ide_package_.com.example.myapplication.Product("Java 程式設計", false)
    )

    // 建立一個現在要顯示的清單
    private var displayList = mutableListOf<com.example.myapplication.Product>()
    private lateinit var adapter: ProductAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        val tabLayout = findViewById<TabLayout>(R.id.tabLayout)

        // 2. 初始顯示：預設顯示「上架中」(isSoldOut = false)
        filterProducts(false)

        // 3. 設定 RecyclerView
        adapter = ProductAdapter(displayList)
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        // 4. 設定 Tab 切換邏輯
        tabLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab?) {
                when (tab?.position) {
                    0 -> filterProducts(false) // 點擊「上架中」
                    1 -> filterProducts(true)  // 點擊「已售完」
                }
                adapter.notifyDataSetChanged() // 刷新畫面
            }
            override fun onTabUnselected(tab: TabLayout.Tab?) {}
            override fun onTabReselected(tab: TabLayout.Tab?) {}
        })
    }

    // 過濾資料的方法
    private fun filterProducts(isSoldOut: Boolean) {
        displayList.clear()
        val filtered = allProducts.filter { it.isSoldOut == isSoldOut }
        displayList.addAll(filtered)
    }
}