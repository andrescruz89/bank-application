package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.mapper.AccountMapper;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;


@Service

public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;
    private final AccountMapper accountMapper;

	public AccountServiceImpl(AccountRepository accountRepository,AccountMapper accountMapper) {
		this.accountRepository = accountRepository;
        this.accountMapper = accountMapper;
	}

    @Override
    public List<AccountDto> getAll() {
        // Get all accounts
		return accountRepository.findAll().stream().map(accountMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public AccountDto getById(Long id) {
        // Get accounts by id
        Account account = accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account Not Found with Id" + id));
		return accountMapper.toDto(account);
    }

    @Override
    public AccountDto create(AccountDto accountDto) {
        // Create account
        if(accountRepository.findByNumber(accountDto.getNumber()).isPresent()){
            throw new ResourceNotFoundException("Exist Account whit number"+ accountDto.getNumber());
        }
        Account account = accountMapper.toEntity(accountDto);
        if(!account.isActive()){
            account.setActive(true);
        }
        Account savedAccount = accountRepository.save(account);
		return accountMapper.toDto(savedAccount);
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        // Update account
        if(accountDto.getId()==null){
            throw new IllegalArgumentException("Id is mandatory");
        }

        Account existingAccount = accountRepository.findById(accountDto.getId()).orElseThrow(() -> new ResourceNotFoundException("Account not found whit ID"+accountDto.getId()));
        accountMapper.updateEntityFromDto(accountDto,existingAccount);
        Account updateAccount = accountRepository.save(existingAccount);
        return accountMapper.toDto(updateAccount);
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        // Partial update account
		Account existingAccount = accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException(" Account not found whit ID"+ id));
        accountMapper.partialUpdateEntityFromDto(partialAccountDto, existingAccount);
        Account updateAccount = accountRepository.save(existingAccount);
		return accountMapper.toDto(updateAccount);
    }

    @Override
    public void deleteById(Long id) {
        // Delete account
        Account account = accountRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Account not found with Id"+ id));
        accountRepository.delete(account);
    }

}
