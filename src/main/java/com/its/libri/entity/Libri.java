package com.its.libri.entity;

public class Libri {

    private Integer id;
    private String nome;
    private String autore;
    private Double prezzo;


public Libri(){

}

public Libri(Integer id, String nome, String autore,Double prezzo) {
    this.id = id;
    this.nome = nome;
    this.autore = autore;
    this.prezzo = prezzo;
}

public Integer getId() {
    return id;
}

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

}
