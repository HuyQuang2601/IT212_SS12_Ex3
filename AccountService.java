package com.abc.bank.ekyc.service;

import com.abc.bank.ekyc.dto.RegisterAccountRequest;
import com.abc.bank.ekyc.dto.RegisterAccountResponse;

/**
 * Service interface defining account registration operations.
 */
public interface AccountService {

    /**
     * Registers a new basic account based on the given request.
     *
     * @param request the registration request containing customer details
     * @return response containing generated account information
     */
    RegisterAccountResponse registerAccount(RegisterAccountRequest request);
}
