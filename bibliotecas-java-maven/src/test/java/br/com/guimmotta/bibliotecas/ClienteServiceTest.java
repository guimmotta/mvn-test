package br.com.guimmotta.bibliotecas;

import br.com.guimmotta.bibliotecas.model.Cliente;
import br.com.guimmotta.bibliotecas.service.ClienteService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ClienteServiceTest {

    private final ClienteService clienteService = new ClienteService();

    @Test
    void deveValidarClienteCorreto() {
        Cliente cliente = new Cliente("Aguinaldo", "aguinaldo@email.com");

        assertTrue(clienteService.clienteValido(cliente));
    }

    @Test
    void deveInvalidarClienteSemEmailCorreto() {
        Cliente cliente = new Cliente("Aguinaldo", "email-invalido");

        assertFalse(clienteService.clienteValido(cliente));
    }
}
