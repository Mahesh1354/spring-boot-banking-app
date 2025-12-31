package com.mahesh.banking.banking_application.repository;

import com.mahesh.banking.banking_application.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}
