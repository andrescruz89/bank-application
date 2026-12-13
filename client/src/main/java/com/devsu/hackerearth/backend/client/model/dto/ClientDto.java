package com.devsu.hackerearth.backend.client.model.dto;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ClientDto {

	private Long id;

	@NotBlank(message = "dni is mandatory")
	private String dni;

	@NotBlank(message = "name is mandatory")
	private String name;

	@NotBlank(message = "password is mandatory")
	private String password;

	private String gender;

	@NotNull(message = "age is mandatory")
	@Positive(message = "age must be greater than zero")
	private int age;

	private String address;
	private String phone;
	private boolean isActive;
}
