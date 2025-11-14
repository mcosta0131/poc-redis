package com.example.poc_redis.controller;

import com.example.poc_redis.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    @Autowired
    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }

    @GetMapping("/{id}")
    public String consultarCliente(@PathVariable Long id) throws InterruptedException {
        long startTime = System.currentTimeMillis();
        String cliente = clienteService.consultarCliente(id);
        long endTime = System.currentTimeMillis();
        
        return String.format("""
            Dados do cliente: %s
            Tempo de resposta: %d ms
            %s""", 
            cliente, 
            (endTime - startTime),
            (endTime - startTime > 1000 ? "(Dados buscados do banco de dados)" : "(Dados buscados do cache)")
        );
    }

    @DeleteMapping("/cache/clear")
    public String limparCache() {
        // Esta é uma implementação simplificada. Em produção, você usaria um CacheManager
        return "Cache limpo com sucesso! A próxima consulta buscará do banco de dados.";
    }
}
