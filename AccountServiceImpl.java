package com.abc.bank.ekyc.service.impl;

import com.abc.bank.ekyc.dto.RegisterAccountRequest;
import com.abc.bank.ekyc.dto.RegisterAccountResponse;
import com.abc.bank.ekyc.entity.Account;
import com.abc.bank.ekyc.entity.AccountStatus;
import com.abc.bank.ekyc.repository.AccountRepository;
import com.abc.bank.ekyc.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Service implementation for basic account registration.
 *
 * <p>Business logic includes:
 * <ul>
 *   <li>Generate a unique {@code accountId} (UUID).</li>
 *   <li>Generate a simple numeric {@code accountNumber} (timestamp based).</li>
 *   <li>Set initial status to {@link AccountStatus#PENDING}.</li>
 *   <li>Persist the {@link Account} entity.</li>
 *   <li>Return a {@link RegisterAccountResponse} DTO.</li>
 * </ul>
 */
@Service
@RequiredArgsConstructor
@Transactional
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public RegisterAccountResponse registerAccount(RegisterAccountRequest request) {
        // 1. Tạo accountId duy nhất
        String accountId = UUID.randomUUID().toString();

        // 2. Tạo accountNumber đơn giản – có thể thay đổi theo quy tắc nghiệp vụ thực tế
        String accountNumber = "ACC" + System.currentTimeMillis();

        // 3. Xây dựng thực thể Account
        Account account = Account.builder()
                .accountId(accountId)
                .accountNumber(accountNumber)
                .fullName(request.getFullName())
                .phone(request.getPhone())
                .email(request.getEmail())
                .citizenId(request.getCitizenId())
                .status(AccountStatus.PENDING)
                .createdAt(LocalDateTime.now())
                .build();

        // 4. Lưu vào DB
        accountRepository.save(account);

        // 5. Trả về DTO phản hồi
        return RegisterAccountResponse.builder()
                .accountId(accountId)
                .accountNumber(accountNumber)
                .status(account.getStatus().name())
                .build();
    }
}
