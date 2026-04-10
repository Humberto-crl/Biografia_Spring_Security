package com.humbertoperez.biografiasecurity.entity;

import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Usuario {

    private String nombre;
    private String email;
    private String password;

    public Usuario() {};
}
