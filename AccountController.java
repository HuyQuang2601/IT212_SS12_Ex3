package com.abc.bank.ekyc.controller;

import com.abc.bank.ekyc.dto.RegisterAccountRequest;
import com.abc.bank.ekyc.dto.RegisterAccountResponse;
import com.abc.bank.ekyc.service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller handling basic account registration endpoints.
 */
@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    /**
     * Đăng ký mở tài khoản cơ bản.
     *
     * @param request thông tin đăng ký từ client
     * @return thông tin tài khoản đã tạo
     */
    @PostMapping("/register")
    public ResponseEntity<RegisterAccountResponse> registerAccount(
            @Valid @RequestBody RegisterAccountRequest request) {
        RegisterAccountResponse response = accountService.registerAccount(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
