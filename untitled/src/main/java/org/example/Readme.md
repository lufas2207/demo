 Program Pemesanan Hotel (Hotel Booking)

 Deskripsi Program
Program **Hotel Booking** ini dibuat untuk menghitung total biaya pemesanan kamar hotel berdasarkan:
- Nama tamu
- Jenis kamar
- Lama menginap
- Harga per malam

Jika tamu menginap lebih dari **5 malam**, maka secara otomatis akan mendapatkan **diskon sebesar 10%**.  
Program ini menerapkan beberapa **teknik refactoring** agar kode lebih bersih, efisien, dan mudah dipahami.

---

 Struktur Program

### 1. `HotelBooking.java`
Kelas ini berisi logika utama pemesanan hotel.

#### 🔹 Atribut:
- `guestName` → Nama tamu
- `roomType` → Jenis kamar
- `stayDuration` → Lama menginap (malam)
- `pricePerNight` → Harga per malam

#### 🔹 Konstanta:
- `DISCOUNT_RATE = 0.1` → Diskon 10%
- `DISCOUNT_MIN_DAYS = 5` → Berlaku jika menginap lebih dari 5 malam

#### 🔹 Metode:
- `calculateTotal()` → Menghitung total harga dengan potongan diskon jika berlaku
- `displayInfo()` → Menampilkan detail pemesanan ke layar
- Getter & Setter untuk mengatur akses atribut secara aman (*Encapsulation*)

---

### 🖥️ 2. `MainApp.java`
Kelas ini merupakan **program utama** yang dijalankan oleh pengguna.

#### Langkah-langkah:
1. Mengambil input dari pengguna menggunakan `Scanner`
2. Membuat objek `HotelBooking`
3. Langsung menampilkan hasil dengan memanggil `displayInfo()`

#### Contoh kode:
```java
new HotelBooking(name, room, nights, price).displayInfo();

Masukkan Nama Tamu: Dwiyoga
Masukkan Jenis Kamar (Standard/Deluxe/Suite): Deluxe
Masukkan Lama Menginap (malam): 6
Masukkan Harga per Malam: Rp500000

===== DETAIL PEMESANAN HOTEL =====
Nama Tamu     : Dwiyoga
Jenis Kamar   : Deluxe
Lama Inap     : 6 malam
Harga/Malam   : Rp500000.0
Total Bayar   : Rp2700000.0
==================================


