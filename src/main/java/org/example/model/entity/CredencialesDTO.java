package org.example.model.entity;

public class CredencialesDTO {
    private String usuario;
    private String password;

    public CredencialesDTO(String usuario, String password) {
        this.usuario = usuario;
        this.password = password;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getPassword() {
        return password;
    }
}
