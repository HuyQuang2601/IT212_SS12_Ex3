package com.abc.bank.ekyc.dto;

import jakarta.validation.constraints.*;
import lombok.*;

/**
 * Request object for basic account registration.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterAccountRequest {

    @NotBlank(message = "Họ và tên không được để trống")
    @Size(max = 100, message = "Tên không được vượt quá 100 ký tự")
    private String fullName;

    @NotBlank(message = "Số điện thoại không được để trống")
    @Pattern(regexp = "^0[89][0-9]{8}$", message = "Số điện thoại không hợp lệ (VD: 09xxxxxxxx hoặc 08xxxxxxxx)")
    private String phone;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    @Size(max = 100, message = "Email không được vượt quá 100 ký tự")
    private String email;

    @NotBlank(message = "Căn cước công dân không được để trống")
    @Pattern(regexp = "^[0-9]{12}$", message = "Căn cước công dân phải gồm 12 chữ số")
    private String citizenId;
}
