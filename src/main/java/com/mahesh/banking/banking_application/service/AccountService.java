package com.mahesh.banking.banking_application.service;

import java.util.List;

import com.mahesh.banking.banking_application.dto.AccountDto;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto deposit(Long id, double amount);
    AccountDto withdraw(Long id, double amount);
    List<AccountDto> getAllAccounts();
    void deleteAccount(Long id);
    AccountDto transferMoney(Long fromAccountId, Long toAccountId, double amount);

}
