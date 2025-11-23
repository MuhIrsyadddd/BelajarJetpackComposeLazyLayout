package com.gun.herolist

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row // // Layout Horizontal (Ke samping)
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn // // Komponen List Vertikal yang efisien
import androidx.compose.foundation.lazy.items // // Fungsi untuk looping data di LazyColumn
import androidx.compose.foundation.shape.CircleShape // // Bentuk Lingkaran
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip // // Modifier untuk memotong bentuk (crop)
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage // // Library 'Coil' untuk load gambar dari URL/Internet
import com.gun.herolist.model.HeroesData // // Data Dummy yang tadi Anda buat
import com.gun.herolist.ui.theme.HerolistTheme

@Composable
fun HeroApp() {
    Box(modifier = Modifier) {
        // 'LazyColumn': Ini adalah komponen paling penting untuk membuat LIST.
        // Dia "Lazy" (Malas) karena hanya menggambar item yang terlihat di layar saja.
        // Jauh lebih ringan daripada 'Column' biasa jika datanya banyak.
        LazyColumn() {

            // 'items': Fungsi khusus LazyColumn untuk menerima List Data.
            // Parameter 1: Sumber data (HeroesData.heroes).
            // Parameter 2 (key): Memberi ID unik ke setiap item.
            //    Ini PENTING untuk performa agar Compose tahu bedanya item A dan B.
            items(HeroesData.heroes, key = { it.id }) { hero -> // 'hero' adalah item saat ini (alias 'it')

                // Memanggil Composable 'HeroesItem' untuk setiap data.
                // Kita "melempar" data nama dan URL foto ke dalamnya.
                HeroesItem(name = hero.name, photoUrl = hero.photoUrl)
            }
        }
    }
}

// Ini adalah "Cetakan" untuk tampilan SATU baris item.
@Composable
fun HeroesItem(name: String, photoUrl: String, modifier: Modifier = Modifier) {
    // 'Row': Menyusun elemen secara horizontal.
    // (Gambar di kiri, Teks di kanan).
    // 'verticalAlignment': Memastikan gambar dan teks rata tengah secara vertikal.
    Row(verticalAlignment = Alignment.CenterVertically) {

        // 'AsyncImage': Komponen dari library Coil.
        // Tugasnya mendownload gambar dari URL dan menampilkannya.
        AsyncImage(
            model = photoUrl, // // URL gambar dari data dummy
            contentDescription = null, // // Deskripsi aksesibilitas
            modifier = modifier
                .padding(8.dp) // // Jarak antar elemen
                .clip(CircleShape) // // MEMOTONG gambar menjadi BULAT (Lingkaran)
                .size(60.dp) // // Ukuran gambar fix 60dp
        )

        // Menampilkan Nama Pahlawan
        Text(
            text = name,
            modifier = modifier
                .fillMaxWidth() // // Teks mengisi sisa lebar layar ke samping
                .padding(start = 16.dp), // // Jarak antara Teks dan Gambar
            fontWeight = FontWeight.Medium // // Huruf agak tebal
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HeroesItemPrev() {
    HerolistTheme {
        // Preview satu item dengan data dummy manual
        HeroesItem("Pangeran Diponegoro", "")
    }
}

@Preview(showBackground = true)
@Composable
fun HeroAppPrev() {
    HerolistTheme {
        // Preview aplikasi utuh dengan list lengkap
        HeroApp()
    }
}