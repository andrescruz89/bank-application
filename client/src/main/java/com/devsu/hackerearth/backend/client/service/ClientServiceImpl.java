package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.client.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.client.mapper.ClientMapper;
import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.model.dto.PartialClientDto;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

@Service

public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;
	private final ClientMapper clientMapper;

	public ClientServiceImpl(ClientRepository clientRepository, ClientMapper clientMapper) {
		this.clientRepository = clientRepository;
		this.clientMapper = clientMapper;
	}

	@Override
	public List<ClientDto> getAll() {
		// Get all clients
		return clientRepository.findAll().stream().map(clientMapper::toDto).collect(Collectors.toList());
	}

	@Override
	public ClientDto getById(Long id) {
		// Get clients by id
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Client not found whit ID" + id));
				ClientDto dto =clientMapper.toDto(client);
				if(dto == null){
					throw new ResourceNotFoundException("Client not found whit ID" + id);
				}
		return clientMapper.toDto(client);
	}

	@Override
	public ClientDto create(ClientDto clientDto) {
		// Create client
		if(clientRepository.findByDni(clientDto.getDni()).isPresent())
		{
			throw new RuntimeException("Client whit" + clientDto.getDni() + "already exist");
		}
		Client client = clientMapper.toEntity(clientDto);
		if(!client.isActive()){
			client.setActive(true);
		}
		Client savedClient = clientRepository.save(client);
		return clientMapper.toDto(savedClient);
	}

	/*@Override
	public ClientDto update(ClientDto clientDto) {
		// Update client
		if(clientDto.getId() == null){
			throw new IllegalArgumentException("Id mandatory for update");
		}
		Client existingClient = clientRepository.findById(clientDto.getId()).orElseThrow(()-> new ResourceNotFoundException("Client not found whit ID " + clientDto.getId()));
		clientMapper.updateEntityFromDto(clientDto, existingClient);
		Client updateClient = clientRepository.save(existingClient);
		return clientMapper.toDto(updateClient);
	}*/

@Override
public ClientDto update(ClientDto dto) {
    Client existing = clientRepository.findById(dto.getId())
        .orElseThrow(() -> new ResourceNotFoundException("Client not found: " + dto.getId()));

    clientMapper.updateEntityFromDto(dto, existing);
    return clientMapper.toDto(clientRepository.save(existing));
}

	@Override
	public ClientDto partialUpdate(Long id, PartialClientDto partialClientDto) {
		// Partial update account
		Client existingClient = clientRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Client not found whit ID " + id));
		clientMapper.partialUpdateEntityFromDto(partialClientDto, existingClient);
		Client updateClient = clientRepository.save(existingClient);
		return clientMapper.toDto(updateClient);
	}

	@Override
	public void deleteById(Long id) {
		// Delete client
		Client client = clientRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Client not found whit ID" + id ));
		clientRepository.delete(client);
	}
}
