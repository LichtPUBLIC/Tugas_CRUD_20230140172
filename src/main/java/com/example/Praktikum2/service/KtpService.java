package com.example.Praktikum2.service;

import com.example.Praktikum2.model.dto.KtpDto;
import com.example.Praktikum2.model.dto.KtpRequest;

import java.util.List;

public interface KtpService {

    KtpDto addKtp(KtpRequest request);

    List<KtpDto> getAllKtp();

    KtpDto getKtpById(Integer id);

    KtpDto updateKtp(Integer id, KtpRequest request);

    void deleteKtp(Integer id);
}
