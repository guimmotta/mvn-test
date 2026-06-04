package br.com.guimmotta.bibliotecas.service;

import br.com.guimmotta.bibliotecas.model.Cliente;
import org.apache.commons.lang3.StringUtils;

public class ClienteService {

    public boolean clienteValido(Cliente cliente) {
        return cliente != null
                && StringUtils.isNotBlank(cliente.getNome())
                && StringUtils.contains(cliente.getEmail(), "@");
    }
}
