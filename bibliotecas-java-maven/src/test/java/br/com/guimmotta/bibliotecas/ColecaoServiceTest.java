package br.com.guimmotta.bibliotecas;

import br.com.guimmotta.bibliotecas.service.ColecaoService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ColecaoServiceTest {

    private final ColecaoService colecaoService = new ColecaoService();

    @Test
    void deveCriarListaImutavel() {
        List<String> lista = colecaoService.criarListaImutavel("Java", "Maven", "Guava");

        assertEquals(3, lista.size());
        assertThrows(UnsupportedOperationException.class, () -> lista.add("Spring"));
    }

    @Test
    void deveContarOcorrencias() {
        List<String> nomes = List.of("Java", "Spring", "Java", "Maven");

        int total = colecaoService.contarOcorrencias(nomes, "Java");

        assertEquals(2, total);
    }
}
