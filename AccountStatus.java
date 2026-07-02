package com.abc.bank.ekyc.entity;

/**
 * Trạng thái của tài khoản sau khi đăng ký.
 */
public enum AccountStatus {
    /**
     * Tài khoản đang chờ được duyệt.
     */
    PENDING,
    /**
     * Tài khoản đã được kích hoạt và có thể sử dụng.
     */
    ACTIVE
}
