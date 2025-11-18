package com.moneytransfer.service;

import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.moneytransfer.entity.Account;
import com.moneytransfer.repository.AccountRepository;

import jakarta.transaction.Transactional;

@Service
public class TransferService {
	private final AccountRepository accountRepository;
	
	public TransferService(AccountRepository accountRepository) {
		this.accountRepository = accountRepository;
	}
	
	@Transactional
	public void transfer(Long fromId, Long toId, BigDecimal amount) {
		if(fromId.equals(toId)) {
			throw new IllegalArgumentException("Source and destination cannot be same.");
		}
		if(amount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Amount must be positive");
		}
		
		
		//pessimistic locking + deadlock prevention
		
		Account from = accountRepository.findById(fromId)
				.orElseThrow(()-> new RuntimeException("From account not found"));
		
		Account to = accountRepository.findById(toId)
				.orElseThrow(()-> new RuntimeException("To account not found"));
		
		if(from.getBalance().compareTo(amount) < 0) {
			throw new RuntimeException("Insufficient balance");
		}
		
		from.setBalance(from.getBalance().subtract(amount));
		to.setBalance(to.getBalance().add(amount));
		
		accountRepository.save(from);
		accountRepository.save(to);
	}
}
