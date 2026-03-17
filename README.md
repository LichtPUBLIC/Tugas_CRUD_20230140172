# Praktikum2 - KTP Management REST API

Aplikasi REST API sederhana untuk manajemen data KTP menggunakan Spring Boot, Spring Data JPA, MySQL, Lombok, MapStruct, dan Validation.

---

## Tampilan Web

> <img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/565056b3-5c02-4d05-a967-467d5cc759af" />


---

## Endpoint API

### Base URL
```
http://localhost:8080/ktp
```

---

### 1. Create KTP (Tambah KTP)

**Endpoint:**
```
POST /ktp
```

**Request Header:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
    "nomorKtp": "1231231231231231",
    "namaLengkap": "Daffa Alyandra",
    "alamat": "Jl. Indonesia",
    "tanggalLahir": "2026-03-06",
    "jenisKelamin": "Laki-laki"
}
```

**Response Body (Success - 201 Created):**
```json
{
    "status": "success",
    "data": {
        "id": 1,
        "nomorKtp": "1231231231231231",
        "namaLengkap": "Daffa Alyandra",
        "alamat": "Jl. Indonesia",
        "tanggalLahir": "2026-03-06",
        "jenisKelamin": "Laki-laki"
    }
}
```

**Response Body (Failed - 400 Bad Request - Field kosong):**
```json
{
    "status": "error",
    "message": "nomorKtp: must not be blank"
}
```

**Response Body (Failed - 400 Bad Request - Nomor KTP sudah terdaftar):**
```json
{
    "status": "error",
    "message": "Nomor KTP sudah terdaftar"
}
```

**Response Body (Failed - 400 Bad Request - Nomor KTP tidak 16 digit):**
```json
{
    "status": "error",
    "message": "nomorKtp: Nomor KTP harus 16 digit"
}
```

---

### 2. Get All KTP (Ambil Semua KTP)

**Endpoint:**
```
GET /ktp
```

**Request Body:**
```
-
```

**Response Body (Success - 200 OK):**
```json
{
    "status": "success",
    "data": [
        {
            "id": 1,
            "nomorKtp": "1231231231231231",
            "namaLengkap": "Daffa Alyandra",
            "alamat": "Jl. Indonesia",
            "tanggalLahir": "2026-03-06",
            "jenisKelamin": "Laki-laki"
        }
    ]
}
```

**Response Body (Failed - 200 OK - Data kosong):**
```json
{
    "status": "success",
    "data": []
}
```

---

### 3. Get KTP By ID (Ambil KTP Berdasarkan ID)

**Endpoint:**
```
GET /ktp/{id}
```

**Contoh:**
```
GET /ktp/1
```

**Request Body:**
```
-
```

**Response Body (Success - 200 OK):**
```json
{
    "status": "success",
    "data": {
        "id": 1,
        "nomorKtp": "1231231231231231",
        "namaLengkap": "Daffa Alyandra",
        "alamat": "Jl. Indonesia",
        "tanggalLahir": "2026-03-06",
        "jenisKelamin": "Laki-laki"
    }
}
```

**Response Body (Failed - 400 Not Found - ID tidak ditemukan):**
```json
{
    "status": "error",
    "message": "Data KTP tidak ditemukan"
}
```

---

### 4. Update KTP (Perbarui Data KTP)

**Endpoint:**
```
PUT /ktp/{id}
```

**Contoh:**
```
PUT /ktp/1
```

**Request Header:**
```
Content-Type: application/json
```

**Request Body:**
```json
{
    "nomorKtp": "1231231231231231",
    "namaLengkap": "Daffa Alyandra Updated",
    "alamat": "Jl. Indonesia Baru",
    "tanggalLahir": "2026-03-06",
    "jenisKelamin": "Laki-laki"
}
```

**Response Body (Success - 200 OK):**
```json
{
    "status": "success",
    "data": {
        "id": 1,
        "nomorKtp": "1231231231231231",
        "namaLengkap": "Daffa Alyandra Updated",
        "alamat": "Jl. Indonesia Baru",
        "tanggalLahir": "2026-03-06",
        "jenisKelamin": "Laki-laki"
    }
}
```

**Response Body (Failed - 400 Not Found - ID tidak ditemukan):**
```json
{
    "status": "error",
    "message": "Data KTP tidak ditemukan"
}
```

**Response Body (Failed - 400 Bad Request - Field kosong):**
```json
{
    "status": "error",
    "message": "namaLengkap: must not be blank"
}
```

**Response Body (Failed - 400 Bad Request - Nomor KTP sudah terdaftar):**
```json
{
    "status": "error",
    "message": "Nomor KTP sudah terdaftar"
}
```

---

### 5. Delete KTP (Hapus KTP)

**Endpoint:**
```
DELETE /ktp/{id}
```

**Contoh:**
```
DELETE /ktp/1
```

**Request Body:**
```
-
```

**Response Body (Success - 200 OK):**
```json
{
    "status": "success delete ktp with id 1"
}
```

**Response Body (Failed - 400 Not Found - ID tidak ditemukan):**
```json
{
    "status": "error",
    "message": "Data KTP tidak ditemukan"
}
```

---
