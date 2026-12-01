package com.dt2.gtavi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

@Entity
public class Arma {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Size(min = 3, max = 100, message = "O nome deve ter de 3 a 100 caracteres")
    @NotBlank(message = "Nome não pode estar em branco")
    private String nome;
    @NotBlank(message = "Fabricante não pode estar em branco")
    private String fabricante;
    @NotBlank(message = "Categoria não pode estar em branco")
    private String categoria;
    @Column(columnDefinition = "TEXT")
    @URL(message = "A imagem deve ser uma URL válida")
    private String imagem;
    @Size(max = 255, message = "A descrição deve ter no máximo 255 caracteres")
    private String descricao;

    public Arma(int id, String nome, String categoria, String fabricante, String imagem, String descricao) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Arma(String nome, String fabricante, String imagem, String categoria, String descricao) {
        this.nome = nome;
        this.fabricante = fabricante;
        this.imagem = imagem;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public Arma() {
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getFabricante() {
        return fabricante;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getImagem() {
        return imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

}
