package br.com.guimmotta.bibliotecas.service;

import org.apache.commons.lang3.StringUtils;

public class TextoService {

    public String normalizarNome(String nome) {
        if (StringUtils.isBlank(nome)) {
            return "Nome não informado";
        }
        return StringUtils.capitalize(nome.trim().toLowerCase());
    }

    public boolean textoValido(String texto) {
        return StringUtils.isNotBlank(texto);
    }
}
