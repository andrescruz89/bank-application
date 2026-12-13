package com.devsu.hackerearth.backend.account.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.devsu.hackerearth.backend.account.model.Transaction;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t FROM Transaction t JOIN Account a ON t.accountId = a.id " +
    "WHERE a.clientId = :clientId AND t.date BETWEEN :startDate AND :endDate ORDER BY t.date ASC")
    List<Transaction> findTransactionByClientAndDateRange(
        @Param("clientId") Long clientId,
        @Param("startDate") java.util.Date dateTransactionStart,
        @Param("endDate") java.util.Date dateTransactionEnd
    );

    Optional<Transaction> findTopByAccountIdAndDateBeforeOrderByDateDesc(Long accountId,java.util.Date date);


}
