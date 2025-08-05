package com.example.restapiucenm;

public class PersonModel {
    private String id;
    private String nombres;
    private String apellidos;

    public PersonModel(String id, String nombres, String apellidos) {
        this.id = id;
        this.nombres = nombres;
        this.apellidos = apellidos;
    }

    public String getId() { return id; }
    public String getNombres() { return nombres; }
    public String getApellidos() { return apellidos; }
}
