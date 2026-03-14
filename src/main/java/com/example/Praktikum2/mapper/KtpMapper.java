package com.example.Praktikum2.mapper;

import com.example.Praktikum2.model.dto.KtpDto;
import com.example.Praktikum2.model.entity.Ktp;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface KtpMapper {

    KtpMapper MAPPER = Mappers.getMapper(KtpMapper.class);

    KtpDto toKtpDto(Ktp ktp);
}
