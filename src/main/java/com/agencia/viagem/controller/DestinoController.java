package com.agencia.viagem.controller;

import com.agencia.viagem.model.Destino;
import com.agencia.viagem.service.DestinoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/destinos")
public class DestinoController {

    private final DestinoService service;

    // Injeção de dependência via construtor (Boas práticas)
    public DestinoController(DestinoService service) {
        this.service = service;
    }

    // 1. POST /destinos -> Cadastrar
    @PostMapping
    public ResponseEntity<Destino> cadastrar(@RequestBody Destino destino) {
        Destino novoDestino = service.cadastrar(destino);
        return new ResponseEntity<>(novoDestino, HttpStatus.CREATED);
    }

    // 2. GET /destinos -> Listar Todos
    @GetMapping
    public ResponseEntity<List<Destino>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    // 3. GET /destinos/pesquisa?termo=Paris -> Pesquisar
    @GetMapping("/pesquisa")
    public ResponseEntity<List<Destino>> pesquisar(@RequestParam String termo) {
        return ResponseEntity.ok(service.pesquisar(termo));
    }

    // 4. GET /destinos/{id} -> Detalhar
    @GetMapping("/{id}")
    public ResponseEntity<Destino> detalhar(@PathVariable Long id) {
        Optional<Destino> destino = service.detalhar(id);
        return destino.map(ResponseEntity::ok)
                      .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // 5. PATCH /destinos/{id}/avaliar?nota=8.5 -> Avaliar Destino
    // Usamos PATCH pois estamos fazendo uma atualização parcial do recurso
    @PatchMapping("/{id}/avaliar")
    public ResponseEntity<?> avaliar(@PathVariable Long id, @RequestParam double nota) {
        try {
            Optional<Destino> destino = service.avaliar(id, nota);
            if (destino.isPresent()) {
                return ResponseEntity.ok(destino.get());
            }
            return ResponseEntity.notFound().build();
            
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // 6. DELETE /destinos/{id} -> Excluir
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (service.excluir(id)) {
            return ResponseEntity.noContent().build(); // Status 204: Sucesso, sem conteúdo para retornar
        }
        return ResponseEntity.notFound().build();
    }
}