package com.devsu.hackerearth.backend.account.events;

import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Value;

@Component
@RequiredArgsConstructor
public class TransactionEventListener {

private final RestTemplate restTemplate;

@Value("${client.service.url:http://localhost:8001}")
private String clientServiceUrl;

@Async
@EventListener
public void handleTransactionCreated(TransactionCreatedEvent event){
  System.out.println("========");
  System.out.println("Hilo Asincrono iniciado"+ Thread.currentThread().getName());
  System.out.println("Notificando mocimiento al microservicio de cliente puerto 8001...");
  System.out.println("client Id"+ event.getClientId());
  System.out.println("Monto de la transacción" + event.getAmount());
   String url = clientServiceUrl + "/api/clients/" + event.getClientId();
  try{
       restTemplate.getForObject(url, Object.class);
    System.out.println("Url" + url + event.getClientId());
    System.out.println("Notificación enciada al cliente" + event.getClientId());
  }catch(Exception e){
    System.out.println("No se pudo notificar al cleinte, pero la transaccion fué exitosa" + url + e.getMessage());
  }
}
}
