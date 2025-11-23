package com.gun.herolist

import android.os.Bundle
import androidx.activity.ComponentActivity // // Kelas dasar untuk aktivitas modern yang support Compose
import androidx.activity.compose.setContent // // Fungsi KUNCI untuk mengaktifkan Compose di Activity ini
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.gun.herolist.ui.theme.HerolistTheme // // Tema aplikasi Anda (Warna, Tipografi, Bentuk)

class MainActivity : ComponentActivity() { // // Kelas utama aplikasi, turunan dari ComponentActivity

    // Fungsi 'onCreate' dipanggil SATU KALI saat aplikasi baru saja dibuka (lahir).
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 'setContent': Ini adalah "Sakelar" atau "Jembatan".
        // Di sini kita bilang: "Hei Android, jangan pakai XML (layout lama),
        // tapi gambarlah tampilan menggunakan Jetpack Compose di dalam blok kurung kurawal ini."
        setContent {

            // 'HerolistTheme': Membungkus seluruh aplikasi dengan Tema yang sudah didefinisikan.
            // Ini memastikan warna gelap/terang, font, dll konsisten di seluruh aplikasi.
            HerolistTheme {

                // 'Surface': Anggap ini sebagai "Kanvas Dasar" atau "Kertas".
                // Wadah paling belakang tempat kita menaruh komponen lain.
                Surface(
                    modifier = Modifier.fillMaxSize(), // // Mengisi seluruh layar HP (Full Screen)
                    color = MaterialTheme.colorScheme.background // // Menggunakan warna background dari tema (biasanya Putih atau Hitam)
                ) {
                    // DI SINI KITA MEMANGGIL UI UTAMA KITA.
                    // 'HeroApp()' adalah fungsi Composable yang Anda buat di file sebelumnya,
                    // yang berisi LazyColumn daftar pahlawan tadi.
                    HeroApp()
                }
            }
        }
    }
}