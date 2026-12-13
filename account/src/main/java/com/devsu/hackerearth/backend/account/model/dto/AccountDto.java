package com.devsu.hackerearth.backend.account.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.PositiveOrZero;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AccountDto {

	private Long id;
	@NotBlank(message="Account Number is Mandatory")
	private String number;

	@NotBlank(message="Account Type is Mandatory")
	private String type;

	@NotNull(message="Initial Balance is Mandatory")
	@PositiveOrZero(message="The opening balance cannot be negativve")
	private double initialAmount;

	private boolean isActive;

	@NotNull(message="ClientId is Mandatory")
	private Long clientId;
}
