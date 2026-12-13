package com.devsu.hackerearth.backend.account.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@GetMapping
	public ResponseEntity<List<AccountDto>> getAll() {
		// api/accounts
		// Get all accounts
		List<AccountDto> accounts = accountService.getAll();
		return ResponseEntity.ok(accounts);
	}

	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> get(@PathVariable Long id) {
		// api/accounts/{id}
		// Get accounts by id
		AccountDto account = accountService.getById(id);
		if (account == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(account);
	}

	@PostMapping
	public ResponseEntity<AccountDto> create(@RequestBody AccountDto accountDto) {
		// api/accounts
		// Create accounts
		AccountDto createAccount = accountService.create(accountDto);
		return new ResponseEntity<>(createAccount, HttpStatus.CREATED);
	}

	/*
	 * @PutMapping("/{id}")
	 * public ResponseEntity<AccountDto> update(@PathVariable Long
	 * id,@Valid @RequestBody AccountDto accountDto){
	 * // api/accounts/{id}
	 * // Update accounts
	 * AccountDto account = accountService.getById(id);
	 * if (account == null) {
	 * return ResponseEntity.notFound().build();
	 * }
	 * AccountDto updateAccount = accountService.update(accountDto);
	 * return ResponseEntity.ok(updateAccount);
	 * }
	 */

	@PutMapping("/{id}")
	public ResponseEntity<AccountDto> update(@PathVariable Long id, @Valid @RequestBody AccountDto accountDto) {
		// api/accounts/{id}
		AccountDto existing = accountService.getById(id);
		if (existing == null) {
			return ResponseEntity.notFound().build();
		}
		//return ResponseEntity.ok(accountService.update(accountDto));
		return ResponseEntity.ok(accountService.update(existing));
	}

	@PatchMapping("/{id}")
	public ResponseEntity<AccountDto> partialUpdate(@PathVariable Long id,
			@RequestBody PartialAccountDto partialAccountDto) {
		// api/accounts/{id}
		// Partial update accounts
		if (accountService.getById(id) == null) {
			return ResponseEntity.notFound().build();
		}
		AccountDto updateAccount = accountService.partialUpdate(id, partialAccountDto);
		return ResponseEntity.ok(updateAccount);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		// api/accounts/{id}
		// Delete accounts
		if (accountService.getById(id) == null) {
			return ResponseEntity.notFound().build();
		}
		accountService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
