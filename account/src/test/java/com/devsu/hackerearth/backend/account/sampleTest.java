package com.devsu.hackerearth.backend.account;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import com.devsu.hackerearth.backend.account.controller.AccountController;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.service.AccountService;

import com.devsu.hackerearth.backend.account.controller.TransactionController;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.service.TransactionService;

@SpringBootTest
public class sampleTest {


	private AccountService accountService = mock(AccountService.class);
	private AccountController accountController = new AccountController(accountService);

	@Test
	void createAccountTest() {
		// Arrange
		AccountDto newAccount = new AccountDto(1L, "number", "savings", 0.0, true, 1L);
		AccountDto createdAccount = new AccountDto(1L, "number", "savings", 0.0, true, 1L);
		when(accountService.create(newAccount)).thenReturn(createdAccount);

		// Act
		ResponseEntity<AccountDto> response = accountController.create(newAccount);

		// Assert
		assertEquals(HttpStatus.CREATED, response.getStatusCode());
		assertEquals(createdAccount, response.getBody());
	}

@Test
void depositTransactionTest() {
    // Arrange
    TransactionService transactionService = mock(TransactionService.class);
    TransactionController transactionController = new TransactionController(transactionService);

    TransactionDto inputDto = new TransactionDto();
    inputDto.setAccountId(1L);
    inputDto.setType("DEPOSIT");
    inputDto.setAmount(500.0);

    TransactionDto outDto = new TransactionDto();
    outDto.setAccountId(1L);
    outDto.setType("DEPOSIT");
    outDto.setAmount(500.0);
    outDto.setBalance(2000.50);

    when(transactionService.create(any(TransactionDto.class))).thenReturn(outDto);

    // Act
    ResponseEntity<TransactionDto> response = transactionController.create(inputDto);

    // Assert
    assertEquals(HttpStatus.CREATED, response.getStatusCode());
    assertNotNull(response.getBody());
    assertEquals(1L, response.getBody().getAccountId());
    assertEquals("DEPOSIT", response.getBody().getType());
    assertEquals(2000.50, response.getBody().getBalance(), 0.001);

    // Verify
    verify(transactionService, times(1)).create(any(TransactionDto.class));
    verifyNoMoreInteractions(transactionService);
}




}

