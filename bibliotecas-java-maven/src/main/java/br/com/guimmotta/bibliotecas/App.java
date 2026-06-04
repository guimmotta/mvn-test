package br.com.guimmotta.bibliotecas;

import br.com.guimmotta.bibliotecas.model.Cliente;
import br.com.guimmotta.bibliotecas.model.Produto;
import br.com.guimmotta.bibliotecas.service.ClienteService;
import br.com.guimmotta.bibliotecas.service.ColecaoService;
import br.com.guimmotta.bibliotecas.service.JsonService;
import br.com.guimmotta.bibliotecas.service.TextoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        TextoService textoService = new TextoService();
        JsonService jsonService = new JsonService();
        ColecaoService colecaoService = new ColecaoService();
        ClienteService clienteService = new ClienteService();

        String nomeNormalizado = textoService.normalizarNome("  aguinaldo  ");
        Produto produto = new Produto("Notebook", new BigDecimal("3500.00"), 2);
        String produtoJson = jsonService.converterProdutoParaJson(produto);
        List<String> tecnologias = colecaoService.criarListaImutavel("Java", "Maven", "JUnit");
        int quantidadeJava = colecaoService.contarOcorrencias(List.of("Java", "Java", "Spring"), "Java");
        boolean clienteValido = clienteService.clienteValido(new Cliente("Aguinaldo", "aguinaldo@email.com"));

        logger.info("Nome normalizado: {}", nomeNormalizado);
        logger.info("Produto em JSON: {}", produtoJson);
        logger.info("Lista criada com Guava: {}", tecnologias);
        logger.info("Quantidade de ocorrências de Java: {}", quantidadeJava);
        logger.info("Cliente válido: {}", clienteValido);
    }
}
