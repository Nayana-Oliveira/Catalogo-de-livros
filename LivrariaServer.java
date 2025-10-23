package com.livraria;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;

public class LivrariaServer {

    public static void main(String[] args) throws Exception {
        int port = 8080;
        HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
        
        server.createContext("/api/livros", new LivroHandler());
        
        server.setExecutor(null); 
        server.start();
        
        System.out.println("Servidor da Livraria iniciado na porta " + port);
        System.out.println("Acesse: http://localhost:8080/api/livros");
    }
}