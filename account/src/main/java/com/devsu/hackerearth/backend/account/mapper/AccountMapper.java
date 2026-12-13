package com.devsu.hackerearth.backend.account.mapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.AccountDto;
import com.devsu.hackerearth.backend.account.model.dto.PartialAccountDto;

@Mapper(componentModel=MappingConstants.ComponentModel.SPRING)

public interface AccountMapper {

  @Mapping (target ="isActive", source="active")
  AccountDto toDto(Account account);

  Account toEntity(AccountDto accountDto);

  void updateEntityFromDto(AccountDto dto,@MappingTarget Account entity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
  )
  @Mapping(target ="id",ignore=true)
  void partialUpdateEntityFromDto(PartialAccountDto dto,@MappingTarget Account entity);
}
