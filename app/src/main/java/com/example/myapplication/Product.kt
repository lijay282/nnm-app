package com.example.myapplication // 這裡會是你自己的套件名稱，不要改動它

data class Product(
    var name: String,        // 書名
    var isSoldOut: Boolean   // 狀態：true 代表售完，false 代表上架中
)