package com.moneytransfer.controller;

import java.math.BigDecimal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.moneytransfer.entity.Account;
import com.moneytransfer.repository.AccountRepository;
import com.moneytransfer.service.TransferService;

@RestController
@RequestMapping("/api")
public class TransferController {
	private final TransferService transferService;
	private final AccountRepository accountRepository;
	
	public TransferController(TransferService transferService, AccountRepository accountRepository) {
		this.transferService = transferService;
		this.accountRepository = accountRepository;
	}
	
	@GetMapping("/accounts/{id}")
	public BigDecimal getBalance(@PathVariable Long id) {
		Account account = accountRepository.findById(id)
							.orElseThrow(()-> new RuntimeException("Account not found"));
		return account.getBalance();
	}
	
	@PostMapping("/transfer")
	public ResponseEntity<String> transfer(@RequestBody TransferRequest request){
		transferService.transfer(request.fromId, request.toId, request.amount);
		return ResponseEntity.ok("transfer successful");
	}
	
	record TransferRequest(Long fromId, Long toId, BigDecimal amount) {}
}
