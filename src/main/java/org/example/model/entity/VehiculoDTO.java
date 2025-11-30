package org.example.model.entity;

public class VehiculoDTO {
    private int id;
    private String marca;
    private String modelo;
    private String matricula;
    private int categoria;

    public VehiculoDTO(int id, String marca, String modelo, String matricula, int categoria) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.matricula = matricula;
        this.categoria = categoria;
    }

    public VehiculoDTO(String marca, String modelo, String matricula, int categoria) {
        this.marca = marca;
        this.modelo = modelo;
        this.matricula = matricula;
        this.categoria = categoria;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public int getCategoria() {
        return categoria;
    }

    public void setCategoria(int categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Id vehiculo: "+id+". Marca: " + marca + ". Modelo: "+modelo+". Matricula: "+matricula+". Categoria: "+categoria;
    }
}
