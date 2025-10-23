package com.livraria;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

public class LivroDAO {

    private static final Map<Long, Livro> banco = new HashMap<>();
    private static final AtomicLong contadorId = new AtomicLong(0);

    static {
        long id1 = contadorId.incrementAndGet();
        banco.put(id1, new Livro(id1, "O Senhor dos Anéis", "J.R.R. Tolkien", "Fantasia", 59.90));
        long id2 = contadorId.incrementAndGet();
        banco.put(id2, new Livro(id2, "O Guia do Mochileiro das Galáxias", "Douglas Adams", "Ficção Científica", 39.90));
        long id3 = contadorId.incrementAndGet();
        banco.put(id3, new Livro(id3, "1984", "George Orwell", "Distopia", 45.50));
    }

    public List<Livro> getAll() {
        return new ArrayList<>(banco.values());
    }

    public Livro getById(long id) {
        return banco.get(id);
    }

    public Livro create(String titulo, String autor, String genero, double preco) {
        long id = contadorId.incrementAndGet();
        Livro novoLivro = new Livro(id, titulo, autor, genero, preco);
        banco.put(id, novoLivro);
        return novoLivro;
    }

    public Livro update(long id, String titulo, String autor, String genero, double preco) {
        if (!banco.containsKey(id)) {
            return null;
        }
        Livro livro = banco.get(id);
        if (titulo != null) livro.setTitulo(titulo);
        if (autor != null) livro.setAutor(autor);
        if (genero != null) livro.setGenero(genero);
        if (preco > 0) livro.setPreco(preco);
        
        banco.put(id, livro);
        return livro;
    }

    public boolean delete(long id) {
        return banco.remove(id) != null;
    }

    public List<Livro> findByAutor(String autor) {
        return banco.values().stream()
                .filter(livro -> livro.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

    public List<Livro> findByGenero(String genero) {
        return banco.values().stream()
                .filter(livro -> livro.getGenero().equalsIgnoreCase(genero))
                .collect(Collectors.toList());
    }
}