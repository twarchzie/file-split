# File Split Menggunakan Queue (Java)

## Deskripsi Program
Program ini dibuat untuk memenuhi tugas mata kuliah pemrograman mahir yang menggunakan bahasa pemrograman Java untuk mensimulasikan proses pemotongan sebuah file teks menjadi beberapa bagian. Program bekerja dengan membaca isi file baris per baris, kemudian membaginya sesuai jumlah bagian yang di input oleh pengguna.

Pada prosesnya, program ini menggunakan struktur data Queue agar data diproses secara berurutan dari baris pertama sampai baris terakhir.

--------------------------------------------------------------------------------------------

## Konsep yang Digunakan
- Queue (FIFO / First In First Out)
- File input dan output (FileReader & FileWriter)
- Perulangan
- Percabangan
- Input dari pengguna

--------------------------------------------------------------------------------------------

## Alur Kerja Program
1. Pengguna memasukkan nama file teks.
2. Program membaca file dan menyimpan setiap baris ke dalam Queue.
3. Program mengecek apakah file kosong atau tidak.
4. Pengguna memasukkan jumlah bagian file.
5. Program membagi isi file menjadi beberapa bagian.
6. Setiap bagian disimpan ke file baru (part1.txt, part2.txt, dan seterusnya).

--------------------------------------------------------------------------------------------

## Cara Menjalankan Program
1. Siapkan file teks yang akan dibagi (contoh: data.txt).
2. Letakkan file tersebut di folder yang sama dengan FileSplit.java.
3. Buka terminal di VS Code.
4. Compile program dengan perintah:
   javac FileSplit.java
5. Jalankan program dengan perintah:
   java FileSplit
6. Masukkan nama file dan jumlah bagian sesuai instruksi program.

--------------------------------------------------------------------------------------------

## Contoh Output
Program akan membuat beberapa file hasil pemotongan, misalnya:
- part1.txt
- part2.txt
- part3.txt

Setiap file berisi bagian dari teks sesuai pembagian yang diminta.

--------------------------------------------------------------------------------------------

## Kesimpulan
Penggunaan Queue pada program ini memudahkan proses pembagian file karena data diproses secara berurutan. Program ini sesuai untuk memahami konsep Queue pada struktur data
dan penerapannya dalam pengolahan file.