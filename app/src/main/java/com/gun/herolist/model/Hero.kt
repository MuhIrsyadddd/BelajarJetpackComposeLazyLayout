package com.gun.herolist.model // // Lokasi folder/package file ini berada

// // 'data class': Kelas khusus di Kotlin yang tujuannya HANYA untuk menyimpan data.
// // Otomatis dibuatkan fungsi toString(), equals(), dll.
data class Hero(
    val id: String,       // // Properti ID (unik) bertipe teks
    val name: String,     // // Properti Nama Pahlawan bertipe teks
    val photoUrl: String  // // Properti Link Gambar (URL) bertipe teks
)