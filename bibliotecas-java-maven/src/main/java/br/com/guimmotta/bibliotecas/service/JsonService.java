package br.com.guimmotta.bibliotecas.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import br.com.guimmotta.bibliotecas.model.Produto;

public class JsonService {

    private final ObjectMapper objectMapper = new ObjectMapper();

    public String converterProdutoParaJson(Produto produto) {
        try {
            return objectMapper.writeValueAsString(produto);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Erro ao converter produto para JSON", e);
        }
    }

    public Produto converterJsonParaProduto(String json) {
        try {
            return objectMapper.readValue(json, Produto.class);
        } catch (JsonProcessingException e) {
            throw new IllegalArgumentException("Erro ao converter JSON para produto", e);
        }
    }
}
