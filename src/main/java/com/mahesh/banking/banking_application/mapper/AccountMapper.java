package com.mahesh.banking.banking_application.mapper;

import com.mahesh.banking.banking_application.dto.AccountDto;
import com.mahesh.banking.banking_application.entity.Account;

public class AccountMapper {

    public static Account mapToAccount(AccountDto dto) {
        return new Account(
                dto.getId(),
                dto.getAccountHolderName(),
                dto.getBalance()
        );
    }

    public static AccountDto mapToAccountDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
    }
}

