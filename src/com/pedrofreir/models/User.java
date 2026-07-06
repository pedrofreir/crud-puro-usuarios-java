package com.pedrofreir.models;

public class User {
    private int id;
    private String nome;
    private String email;
    private String password;

    public User(int id, String nome, String email, String password){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.password = password;
    }

    //GETTERS

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public String getNome() {
        return nome;
    }

    public int getId() {
        return id;
    }

    //SETTERS

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
