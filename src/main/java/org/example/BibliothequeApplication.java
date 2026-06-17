package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BibliothequeApplication {
    public static void main(String[] args) {
        SpringApplication.run(BibliothequeApplication.class, args);
        System.out.println("==========================");
        System.out.println("Application demarree avec succes!");
        System.out.println("http://localhost:8089/api/books");
        System.out.println("http://localhost:8089/api/users");
        System.out.println("http://localhost:8089/api/borrowings");
        System.out.println("==========================");
    }
}