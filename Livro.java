package com.livraria;

public class Livro {
    private long id;
    private String titulo;
    private String autor;
    private String genero;
    private double preco;

    public Livro(long id, String titulo, String autor, String genero, double preco) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.preco = preco;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }
    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }
    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return String.format(
            "{\"id\": %d, \"titulo\": \"%s\", \"autor\": \"%s\", \"genero\": \"%s\", \"preco\": %.2f}",
            id, titulo, autor, genero, preco
        );
    }
}