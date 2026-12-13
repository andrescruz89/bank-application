package com.devsu.hackerearth.backend.account.events;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TransactionCreatedEvent {
  private Long transactionId;
  private Long accountId;
  private Long clientId;
  private Double amount;
}
