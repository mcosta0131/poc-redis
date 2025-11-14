package com.example.poc_redis.service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class ClienteService {

    // Simulando um banco de dados em memória
    private final Map<Long, String> database = new HashMap<>();
    
    public ClienteService() {
        // Dados iniciais para simulação
        database.put(1L, "João Silva");
        database.put(2L, "Maria Oliveira");
        database.put(3L, "Carlos Souza");
    }

    /**
     * Simula uma consulta demorada ao banco de dados
     * O resultado é armazenado em cache automaticamente pelo Spring Cache
     */
    @Cacheable(value = "clientes", key = "#id")
    public String consultarCliente(Long id) throws InterruptedException {
        // Simula uma consulta demorada
        TimeUnit.SECONDS.sleep(2);
        
        return database.getOrDefault(id, "Cliente não encontrado");
    }
}
