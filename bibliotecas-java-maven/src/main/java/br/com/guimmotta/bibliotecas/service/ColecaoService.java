package br.com.guimmotta.bibliotecas.service;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multiset;
import com.google.common.collect.HashMultiset;

import java.util.List;

public class ColecaoService {

    public List<String> criarListaImutavel(String primeiro, String segundo, String terceiro) {
        return ImmutableList.of(primeiro, segundo, terceiro);
    }

    public int contarOcorrencias(List<String> nomes, String nomeBuscado) {
        Multiset<String> contador = HashMultiset.create(nomes);
        return contador.count(nomeBuscado);
    }
}
