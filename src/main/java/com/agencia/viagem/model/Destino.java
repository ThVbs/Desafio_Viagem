package com.agencia.viagem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "destinos")
public class Destino {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nome;
    private String localizacao;
    private String descricao;
    
    // Variáveis para gerenciar a nota (Avaliação 1 a 10)
    private int quantidadeAvaliacoes = 0;
    private double somaNotas = 0.0;
    private double notaMedia = 0.0;

    public Destino() {}

    public Destino(Long id, String nome, String localizacao, String descricao) {
        this.id = id;
        this.nome = nome;
        this.localizacao = localizacao;
        this.descricao = descricao;
    }

    public void adicionarAvaliacao(double nota) {
        this.quantidadeAvaliacoes++;
        this.somaNotas += nota;
        this.notaMedia = this.somaNotas / this.quantidadeAvaliacoes;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public double getNotaMedia() { return notaMedia; }
    public int getQuantidadeAvaliacoes() { return quantidadeAvaliacoes; }
}