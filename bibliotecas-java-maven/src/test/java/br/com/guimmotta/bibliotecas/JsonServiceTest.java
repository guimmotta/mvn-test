package br.com.guimmotta.bibliotecas;

import br.com.guimmotta.bibliotecas.model.Produto;
import br.com.guimmotta.bibliotecas.service.JsonService;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonServiceTest {

    private final JsonService jsonService = new JsonService();

    @Test
    void deveConverterProdutoParaJson() {
        Produto produto = new Produto("Mouse", new BigDecimal("99.90"), 5);

        String json = jsonService.converterProdutoParaJson(produto);

        assertTrue(json.contains("Mouse"));
        assertTrue(json.contains("99.90"));
    }

    @Test
    void deveConverterJsonParaProduto() {
        String json = "{\"nome\":\"Teclado\",\"preco\":150.00,\"quantidade\":3}";

        Produto produto = jsonService.converterJsonParaProduto(json);

        assertEquals("Teclado", produto.getNome());
        assertEquals(new BigDecimal("150.00"), produto.getPreco());
        assertEquals(3, produto.getQuantidade());
    }
}
