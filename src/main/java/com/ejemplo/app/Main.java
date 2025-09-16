package com.ejemplo.app;

import com.ejemplo.model.Usuario;

public class Main {
    public static void main(String[] args) {
        Usuario usuario1 = Usuario.builder()
                .id(1L)
                .nombre("Juan Pérez")
                .email("juan.perez@example.com")
                .build();

        Usuario usuario2 = Usuario.builder()
                .id(2L)
                .nombre("María López")
                .email("maria.lopez@example.com")
                .build();

        System.out.println(usuario1);
        System.out.println(usuario2);
    }
}
