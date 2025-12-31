package com.mahesh.banking.banking_application.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mahesh.banking.banking_application.dto.AccountDto;
import com.mahesh.banking.banking_application.entity.Account;
import com.mahesh.banking.banking_application.mapper.AccountMapper;
import com.mahesh.banking.banking_application.repository.AccountRepository;
import com.mahesh.banking.banking_application.service.AccountService;

import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountServiceImpl implements AccountService {

	private AccountRepository accountRepository;

	@Autowired
	public AccountServiceImpl(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}

	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		Account account = AccountMapper.mapToAccount(accountDto);
		Account savedAccount = accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto getAccountById(Long id) {

		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

		return AccountMapper.mapToAccountDto(account);
	}

	@Override
	@Transactional
	public AccountDto deposit(Long id, double amount) {

		if (amount <= 0) {
			throw new RuntimeException("Deposit amount must be greater than zero");
		}

		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

		account.setBalance(account.getBalance() + amount);

		Account savedAccount = accountRepository.save(account);

		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	@Transactional
	public AccountDto withdraw(Long id, double amount) {

		if (amount <= 0) {
			throw new RuntimeException("Withdrawal amount must be greater than zero");
		}

		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

		if (account.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance");
		}

		account.setBalance(account.getBalance() - amount);

		Account updatedAccount = accountRepository.save(account);

		return AccountMapper.mapToAccountDto(updatedAccount);
	}

	@Override
	public List<AccountDto> getAllAccounts() {

		List<Account> accounts = accountRepository.findAll();

		return accounts.stream().map(AccountMapper::mapToAccountDto).collect(Collectors.toList());
	}

	@Override
	public void deleteAccount(Long id) {

		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found with id: " + id));

		accountRepository.delete(account);
	}

	@Override
	@Transactional
	public AccountDto transferMoney(Long fromAccountId, Long toAccountId, double amount) {

		if (amount <= 0) {
			throw new RuntimeException("Transfer amount must be greater than zero");
		}

		Account fromAccount = accountRepository.findById(fromAccountId)
				.orElseThrow(() -> new RuntimeException("Source account not found"));

		Account toAccount = accountRepository.findById(toAccountId)
				.orElseThrow(() -> new RuntimeException("Target account not found"));

		if (fromAccount.getBalance() < amount) {
			throw new RuntimeException("Insufficient balance");
		}

		// Withdraw
		fromAccount.setBalance(fromAccount.getBalance() - amount);

		// Deposit
		toAccount.setBalance(toAccount.getBalance() + amount);

		accountRepository.save(fromAccount);
		accountRepository.save(toAccount);

		return AccountMapper.mapToAccountDto(fromAccount);
	}

}
