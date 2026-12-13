package com.devsu.hackerearth.backend.account.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;

@Mapper(componentModel=MappingConstants.ComponentModel.SPRING)

public interface TransactionMapper {
TransactionDto toDto(Transaction transaction);
Transaction toEntity(TransactionDto transactionDto);

@Mapping(target="id",ignore=true)
@Mapping(target = "balance",ignore=true)
Transaction toEntity(Transaction dto);
}
