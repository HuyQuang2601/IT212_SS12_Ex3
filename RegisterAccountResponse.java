package com.abc.bank.ekyc.dto;

import lombok.*;

/**
 * Response object for basic account registration.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterAccountResponse {
    /**
     * Unique account identifier (UUID).
     */
    private String accountId;

    /**
     * Số tài khoản được sinh tự động.
     */
    private String accountNumber;

    /**
     * Trạng thái tài khoản hiện tại: PENDING hoặc ACTIVE.
     */
    private String status;
}
