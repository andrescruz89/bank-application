package com.devsu.hackerearth.backend.account.service;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.transaction.Transactional;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.events.TransactionCreatedEvent;
import com.devsu.hackerearth.backend.account.exception.InsufficientBalanceException;
import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.mapper.TransactionMapper;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final TransactionMapper transactionMapper;
    private final ApplicationEventPublisher eventPublisher;

    public TransactionServiceImpl(TransactionRepository transactionRepository,
         AccountRepository accountRepository,TransactionMapper transactionMapper,
        ApplicationEventPublisher eventPublisher) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
        this.transactionMapper = transactionMapper;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public List<TransactionDto> getAll() {
        return transactionRepository.findAll().stream().map(transactionMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public TransactionDto getById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id:" + id));
        return transactionMapper.toDto(transaction);
    }

    @Override
    @Transactional
    public TransactionDto create(TransactionDto transactionDto) {
        Account account = accountRepository.findById(transactionDto.getAccountId()).orElseThrow(()->new ResourceNotFoundException("Account not found whit id" + transactionDto.getAccountId()));
        Double newBalance = account.getInitialAmount() + transactionDto.getAmount();
        if(newBalance < 0){
            throw new InsufficientBalanceException("Saldo no disponible");
        }
        account.setInitialAmount(newBalance);
        accountRepository.save(account);
        Transaction transaction = transactionMapper.toEntity(transactionDto);
        transaction.setBalance(newBalance);
        if(transaction.getDate()==null){
            transaction.setDate(new Date());
        }
        Transaction savedTransaction = transactionRepository.save(transaction);

        TransactionCreatedEvent event = new TransactionCreatedEvent(
            savedTransaction.getId(),
            account.getId(),
            account.getClientId(),
            savedTransaction.getAmount());
            eventPublisher.publishEvent(event);
        return transactionMapper.toDto(savedTransaction);
            }

    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        // Report
        List<Transaction> transactions = transactionRepository.findTransactionByClientAndDateRange(clientId,
            dateTransactionStart, dateTransactionEnd);

        return transactions.stream().map(t->{
            Account account = accountRepository.findById(t.getAccountId()).orElseThrow(()->new ResourceNotFoundException("Account not found whit id" + t.getAccountId()));

            BankStatementDto dto = new BankStatementDto();
            dto.setDate(t.getDate());
            dto.setClient(account.getClientId().toString());
            dto.setAccountNumber(account.getNumber());
            dto.setAccountType(account.getType());
            dto.setBalance(t.getBalance());
            dto.setActive(account.isActive());
            dto.setTransactionType(t.getType());
            dto.setAmount(t.getAmount());
            Optional<Transaction> previousTransaction = transactionRepository.findTopByAccountIdAndDateBeforeOrderByDateDesc(t.getAccountId(), t.getDate());
            Double initialAmountForThisRow;
            if(previousTransaction.isPresent()){
                initialAmountForThisRow=previousTransaction.get().getBalance();
            }else{
                initialAmountForThisRow=t.getBalance() -t.getAmount();
            }
            dto.setInitialAmount(initialAmountForThisRow);
            return dto;
        }).collect(Collectors.toList());
    }
}
