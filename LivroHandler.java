package com.livraria;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.io.OutputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LivroHandler implements HttpHandler {

    private final LivroDAO livroDAO = new LivroDAO();

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();
        URI uri = exchange.getRequestURI();
        Map<String, String> params = parseQueryParams(uri.getQuery());

        String response = "";
        int statusCode = 200;

        try {
            switch (method) {
                case "GET":
                    response = handleGet(params);
                    break;
                case "POST":
                    response = handlePost(params);
                    statusCode = 201;
                    break;
                case "PUT":
                    response = handlePut(params);
                    break;
                case "DELETE":
                    response = handleDelete(params);
                    break;
                default:
                    response = "{\"erro\": \"Metodo nao suportado\"}";
                    statusCode = 405;
                    break;
            }
        } catch (NumberFormatException e) {
            response = "{\"erro\": \"ID ou preco invalido\"}";
            statusCode = 400;
        } catch (Exception e) {
            response = "{\"erro\": \"" + e.getMessage() + "\"}";
            statusCode = 400;
        }

        exchange.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        exchange.sendResponseHeaders(statusCode, response.getBytes("UTF-8").length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(response.getBytes("UTF-8"));
        }
    }

    private String handleGet(Map<String, String> params) {
        if (params.containsKey("id")) {
            long id = Long.parseLong(params.get("id"));
            Livro livro = livroDAO.getById(id);
            return livro != null ? livro.toString() : "{\"erro\": \"Livro nao encontrado\"}";
        }
        if (params.containsKey("autor")) {
            List<Livro> livros = livroDAO.findByAutor(params.get("autor"));
            return livros.toString();
        }
        if (params.containsKey("genero")) {
            List<Livro> livros = livroDAO.findByGenero(params.get("genero"));
            return livros.toString();
        }
        return livroDAO.getAll().toString();
    }

    private String handlePost(Map<String, String> params) {
        if (!params.containsKey("titulo") || !params.containsKey("autor") || !params.containsKey("genero") || !params.containsKey("preco")) {
            throw new RuntimeException("Parametros faltando (titulo, autor, genero, preco)");
        }
        String titulo = params.get("titulo");
        String autor = params.get("autor");
        String genero = params.get("genero");
        double preco = Double.parseDouble(params.get("preco"));
        
        Livro novoLivro = livroDAO.create(titulo, autor, genero, preco);
        return novoLivro.toString();
    }

    private String handlePut(Map<String, String> params) {
        if (!params.containsKey("id")) {
            throw new RuntimeException("Parametro 'id' e obrigatorio para atualizar");
        }
        long id = Long.parseLong(params.get("id"));
        String titulo = params.getOrDefault("titulo", null);
        String autor = params.getOrDefault("autor", null);
        String genero = params.getOrDefault("genero", null);
        double preco = params.containsKey("preco") ? Double.parseDouble(params.get("preco")) : -1.0;

        Livro livroAtualizado = livroDAO.update(id, titulo, autor, genero, preco);
        return livroAtualizado != null ? livroAtualizado.toString() : "{\"erro\": \"Livro nao encontrado para atualizar\"}";
    }

    private String handleDelete(Map<String, String> params) {
        if (!params.containsKey("id")) {
            throw new RuntimeException("Parametro 'id' e obrigatorio para deletar");
        }
        long id = Long.parseLong(params.get("id"));
        boolean deletado = livroDAO.delete(id);
        return deletado ? "{\"mensagem\": \"Livro deletado com sucesso\"}" : "{\"erro\": \"Livro nao encontrado\"}";
    }

    private Map<String, String> parseQueryParams(String query) {
        Map<String, String> params = new HashMap<>();
        if (query != null && !query.isEmpty()) {
            for (String param : query.split("&")) {
                String[] pair = param.split("=");
                if (pair.length == 2) {
                    try {
                        String key = java.net.URLDecoder.decode(pair[0], "UTF-8");
                        String value = java.net.URLDecoder.decode(pair[1], "UTF-8");
                        params.put(key, value);
                    } catch (Exception e) {
                       e.printStackTrace();
                    }
                }
            }
        }
        return params;
    }
}