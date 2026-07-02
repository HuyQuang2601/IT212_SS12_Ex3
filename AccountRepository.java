package com.abc.bank.ekyc.repository;

import com.abc.bank.ekyc.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repository for accessing {@link Account} entities.
 */
public interface AccountRepository extends JpaRepository<Account, Long> {
    /**
     * Find account by its unique accountId.
     */
    Optional<Account> findByAccountId(String accountId);
}
