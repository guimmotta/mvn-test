package br.com.guimmotta.bibliotecas;

import br.com.guimmotta.bibliotecas.service.TextoService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TextoServiceTest {

    private final TextoService textoService = new TextoService();

    @Test
    void deveNormalizarNome() {
        String resultado = textoService.normalizarNome("  AGUINALDO  ");

        assertEquals("Aguinaldo", resultado);
    }

    @Test
    void deveRetornarNomeNaoInformadoQuandoTextoForVazio() {
        String resultado = textoService.normalizarNome("   ");

        assertEquals("Nome não informado", resultado);
    }

    @Test
    void deveValidarTexto() {
        assertTrue(textoService.textoValido("Java"));
        assertFalse(textoService.textoValido("   "));
    }
}
