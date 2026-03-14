package com.example.Praktikum2.controller;

import com.example.Praktikum2.model.dto.KtpDto;
import com.example.Praktikum2.model.dto.KtpRequest;
import com.example.Praktikum2.service.KtpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class KtpController {

    @Autowired
    private KtpService ktpService;

    @PostMapping(
            value = "/ktp",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> addKtp(@RequestBody KtpRequest request) {
        KtpDto ktpDto = ktpService.addKtp(request);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(Map.of("status", "success", "data", ktpDto));
    }

    @GetMapping(
            value = "/ktp",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> getAllKtp() {
        List<KtpDto> ktpList = ktpService.getAllKtp();
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("status", "success", "data", ktpList));
    }

    @GetMapping(
            value = "/ktp/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> getKtpById(@PathVariable Integer id) {
        KtpDto ktpDto = ktpService.getKtpById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("status", "success", "data", ktpDto));
    }

    @PutMapping(
            value = "/ktp/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> updateKtp(
            @PathVariable Integer id,
            @RequestBody KtpRequest request) {
        KtpDto ktpDto = ktpService.updateKtp(id, request);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("status", "success", "data", ktpDto));
    }

    @DeleteMapping(
            value = "/ktp/{id}",
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<Map<String, Object>> deleteKtp(@PathVariable Integer id) {
        ktpService.deleteKtp(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(Map.of("status", "success", "message", "success delete ktp with id " + id));
    }
}
