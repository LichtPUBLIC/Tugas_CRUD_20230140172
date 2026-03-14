package com.example.Praktikum2.model.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class KtpRequest {

    @NotBlank
    @Size(min = 16, max = 16)
    @Pattern(regexp = "\\d{16}")
    private String nomorKtp;

    @NotBlank
    private String namaLengkap;

    @NotBlank
    private String alamat;

    @NotNull
    private LocalDate tanggalLahir;

    @NotBlank
    @Pattern(regexp = "Laki-laki|Perempuan")
    private String jenisKelamin;
}
