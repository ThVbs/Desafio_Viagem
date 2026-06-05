package com.agencia.viagem.service;

import com.agencia.viagem.model.Destino;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class DestinoService {
    
    // Banco de dados em memória
    private final List<Destino> destinos = new ArrayList<>();
    private final AtomicLong geradorId = new AtomicLong();

    // 1. Cadastrar Destino
    public Destino cadastrar(Destino destino) {
        destino.setId(geradorId.incrementAndGet());
        destinos.add(destino);
        return destino;
    }

    // 2. Listar Todos
    public List<Destino> listarTodos() {
        return destinos;
    }

    // 3. Pesquisar por nome ou localização
    public List<Destino> pesquisar(String termo) {
        String termoLower = termo.toLowerCase();
        return destinos.stream()
                .filter(d -> d.getNome().toLowerCase().contains(termoLower) || 
                             d.getLocalizacao().toLowerCase().contains(termoLower))
                .collect(Collectors.toList());
    }

    // 4. Detalhar Destino Específico
    public Optional<Destino> detalhar(Long id) {
        return destinos.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst();
    }

    // 5. Avaliar Destino (1 a 10)
    public Optional<Destino> avaliar(Long id, double nota) {
        if (nota < 1 || nota > 10) {
            throw new IllegalArgumentException("A nota deve ser entre 1 e 10.");
        }
        
        Optional<Destino> destinoOpt = detalhar(id);
        destinoOpt.ifPresent(destino -> destino.adicionarAvaliacao(nota));
        
        return destinoOpt;
    }

    // 6. Excluir Destino
    public boolean excluir(Long id) {
        return destinos.removeIf(d -> d.getId().equals(id));
    }
}