package com.devsu.hackerearth.backend.client;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.devsu.hackerearth.backend.client.controller.ClientController;
import com.devsu.hackerearth.backend.client.model.dto.ClientDto;
import com.devsu.hackerearth.backend.client.service.ClientService;

@SpringBootTest
public class sampleTest {

	private ClientService clientService = mock(ClientService.class);
	private ClientController clientController = new ClientController(clientService);

    @Test
    void createClientTest() {
        // Arrange
        ClientDto newClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        ClientDto createdClient = new ClientDto(1L, "Dni", "Name", "Password", "Gender", 1, "Address", "9999999999", true);
        when(clientService.create(newClient)).thenReturn(createdClient);

        // Act
        ResponseEntity<ClientDto> response = clientController.create(newClient);

        // Assert
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(createdClient, response.getBody());
    }

@Test
void updateClientTest() {
    ClientDto clientToUpdate = new ClientDto(1L,"NuevoDni","Nuevo Nombre","Nueva Password","M",33,"Calle 1234","18745455",true);
    ClientDto existing       = new ClientDto(1L,"Dni","Nombre","Password","M",30,"Calle 1","123456789",true);
    ClientDto updated        = new ClientDto(1L,"NuevoDni","Nuevo Nombre","Nueva Password","M",33,"Calle 1234","18745455",true);

    when(clientService.getById(1L)).thenReturn(existing);

    when(clientService.update(existing)).thenReturn(updated);

    // Act
    ResponseEntity<ClientDto> response = clientController.update(1L, clientToUpdate);

    // Assert
    assertEquals(HttpStatus.OK, response.getStatusCode());
    assertEquals(updated, response.getBody());
    assertEquals("Nuevo Nombre", response.getBody().getName());

    verify(clientService).getById(1L);
    verify(clientService).update(existing);
}


}
