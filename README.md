Sleep Tracker

Deskripsi Umum

Program Sleep Tracker After adalah aplikasi Java sederhana yang berfungsi untuk mencatat waktu tidur dan waktu bangun pengguna. Program ini akan menghitung berapa lama pengguna tidur dan memberikan evaluasi kualitas tidurnya berdasarkan durasi tersebut.

Aplikasi ini menerapkan konsep Object-Oriented Programming (OOP) seperti:

Encapsulation (melalui atribut private)

Class dan Object

Method dengan parameter dan return value

Deskripsi Kelas dan Strukturnya
Class SleepData

Fungsi:
Menyimpan data pribadi pengguna seperti nama, waktu tidur, dan waktu bangun.

Atribut:

| Nama Atribut | Tipe Data | Keterangan                                                        |
| ------------ | --------- | ----------------------------------------------------------------- |
| `name`       | `String`  | Menyimpan nama pengguna                                           |
| `sleepTime`  | `double`  | Menyimpan waktu tidur (format desimal, misalnya 22.5 untuk 22:30) |
| `wakeTime`   | `double`  | Menyimpan waktu bangun (format desimal, misalnya 6.5 untuk 06:30) |

Constructor:

public SleepData(String name, double sleepTime, double wakeTime)


Digunakan untuk menginisialisasi data pengguna saat objek dibuat.

| Nama Method      | Return Type | Deskripsi                   |
| ---------------- | ----------- | --------------------------- |
| `getName()`      | `String`    | Mengembalikan nama pengguna |
| `getSleepTime()` | `double`    | Mengembalikan waktu tidur   |
| `getWakeTime()`  | `double`    | Mengembalikan waktu bangun  |

Class SleepCalculator

Fungsi:
Melakukan perhitungan durasi tidur dan memberikan penilaian terhadap kualitas tidur.

| Nama Method                                            | Parameter                    | Return Type | Deskripsi                                                                                                                                                   |
| ------------------------------------------------------ | ---------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `calculateDuration(double sleepTime, double wakeTime)` | Waktu tidur dan waktu bangun | `double`    | Menghitung berapa lama pengguna tidur. Jika waktu bangun lebih kecil dari waktu tidur (melewati tengah malam), maka akan disesuaikan dengan format 24 jam.  |
| `evaluateSleepQuality(double duration)`                | Durasi tidur                 | `String`    | Menilai kualitas tidur berdasarkan lama tidur: <br>• <6 jam → "Kualitas tidurmu kurang" <br>• 6–8 jam → "Tidurmu cukup" <br>• >8 jam → "Tidurmu berlebihan" |

Class SleepTrackerAfter

Fungsi:
Kelas utama (main class) yang menjalankan keseluruhan program.

Method:

| Nama Method                                                   | Return Type | Deskripsi                                                                                                    |
| ------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ |
| `main(String[] args)`                                         | `void`      | Titik awal program. Mengambil input pengguna, memanggil method dari kelas lain, dan menampilkan hasil akhir. |
| `displayResult(String name, double duration, String quality)` | `void`      | Menampilkan hasil perhitungan durasi dan evaluasi kualitas tidur di layar.                                   |

Logika Perhitungan Durasi
if (wakeTime < sleepTime) {
return (24 - sleepTime) + wakeTime;
} else {
return wakeTime - sleepTime;
}


Contoh:

Waktu tidur: 22.5

Waktu bangun: 6.5
Durasi = (24 - 22.5) + 6.5 = 8 jam
