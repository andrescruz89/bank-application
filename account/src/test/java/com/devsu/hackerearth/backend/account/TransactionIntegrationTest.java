package com.devsu.hackerearth.backend.account;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import com.devsu.hackerearth.backend.account.controller.TransactionController;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.service.TransactionService;
import com.fasterxml.jackson.databind.ObjectMapper;


@WebMvcTest(TransactionController.class)
public class TransactionIntegrationTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private TransactionService transactionService;

	@Autowired
	private ObjectMapper objectMapper;

	@Test
	void testCreateDepositEndpoint() throws Exception {
		TransactionDto inputDto = new TransactionDto();
		inputDto.setAccountId(1l);
		inputDto.setType("DEPOSIT");
		inputDto.setAmount(500.0);

		TransactionDto outputDto = new TransactionDto();
		outputDto.setId(1L);
		outputDto.setBalance(2000.50);

		when(transactionService.create(any(TransactionDto.class))).thenReturn(outputDto);

		mockMvc.perform(post("/api/transactions")
				.contentType(MediaType.APPLICATION_JSON)
				.content(objectMapper.writeValueAsString(inputDto)))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.balance").value(2000.50))
				.andExpect(jsonPath("$.id").value(1L));
	}

}
