package com.devsu.hackerearth.backend.client.model;

import javax.persistence.Entity;
import javax.persistence.Table;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
@Data
@EqualsAndHashCode(callSuper = true)

@Entity
@Getter
@Setter
@Table(name="client")
public class Client extends Person {
	private String password;
	private boolean isActive;
}
