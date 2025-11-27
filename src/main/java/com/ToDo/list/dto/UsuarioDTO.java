package com.ToDo.list.dto;

import com.ToDo.list.entity.Usuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class UsuarioDTO {

    private long id;
    @NotBlank(message = "Digite um nome valido")
    private String nome;
    @NotBlank(message = "Digite um nome valido") @Email
    private String email;
    @NotBlank(message = "Digite um nome valido")
    @Size(min = 6, max = 25)
    private String senha;

    public UsuarioDTO() {
    }

    public UsuarioDTO(Usuario usuario) {
        this.nome = usuario.getNome();
        this.email = usuario.getEmail();
    }

    public UsuarioDTO(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }



public long getId() {
    return id;
}

public void setId(long id) {
    this.id = id;
}
}
