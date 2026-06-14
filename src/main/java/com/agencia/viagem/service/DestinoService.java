package com.agencia.viagem.service;

import com.agencia.viagem.model.Destino;
import com.agencia.viagem.repository.DestinoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DestinoService {
    
    private final DestinoRepository repository;

    public DestinoService(DestinoRepository repository) {
        this.repository = repository;
    }

    public Destino cadastrar(Destino destino) {
        return repository.save(destino);
    }

    public List<Destino> listarTodos() {
        return repository.findAll();
    }

    public List<Destino> pesquisar(String termo) {
        return repository.findByNomeContainingIgnoreCaseOrLocalizacaoContainingIgnoreCase(termo, termo);
    }

    public Optional<Destino> detalhar(Long id) {
        return repository.findById(id);
    }

    public Optional<Destino> avaliar(Long id, double nota) {
        if (nota < 1 || nota > 10) {
            throw new IllegalArgumentException("A nota deve ser entre 1 e 10.");
        }
        
        Optional<Destino> destinoOpt = repository.findById(id);
        if (destinoOpt.isPresent()) {
            Destino destino = destinoOpt.get();
            destino.adicionarAvaliacao(nota);
            repository.save(destino); // Salva a nova nota no banco
        }
        
        return destinoOpt;
    }

    public boolean excluir(Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}