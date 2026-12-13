package com.devsu.hackerearth.backend.client.mapper;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;

@Mapper(componentModel=MappingConstants.ComponentModel.SPRING)

public interface ClientMapper {
  //@Mapping (target ="isActive", source="active")
  ClientDto toDto(Client client);

  //@Mapping (target ="active", source="isActive")
  Client toEntity(ClientDto clientDto);

  //@Mapping (target ="isActive", source="active")
  void updateEntityFromDto(ClientDto dto,@MappingTarget Client entity);

  @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
    unmappedTargetPolicy = ReportingPolicy.IGNORE
  )
  @Mapping(target="id",ignore=true)
  //@Mapping (target ="active", source="isActive")
  void partialUpdateEntityFromDto(PartialClientDto dto,@MappingTarget Client entity);
}
