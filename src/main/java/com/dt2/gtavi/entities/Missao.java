package com.dt2.gtavi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

@Entity
public class Missao {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Size(min = 3, max = 100, message = "O nome deve ter de 3 a 100 caracteres")
    @NotBlank(message = "Nome não pode estar em branco")
    private String nome;
    @NotBlank(message = "Local não pode estar em branco")
    private String local;
    @Column(columnDefinition = "TEXT")
    @URL(message = "A imagem deve ser uma URL válida")
    private String imagem;
    private String descricao;

    public Missao(int id, String nome, String local, String imagem, String descricao) {
        this.id = id;
        this.nome = nome;
        this.local = local;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Missao(String nome, String local, String imagem, String descricao) {
        this.nome = nome;
        this.local = local;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Missao(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}