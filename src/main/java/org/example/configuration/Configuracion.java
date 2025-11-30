package org.example.configuration;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class Configuracion {
    private String url;
    private String user;
    private String password;
    private static Configuracion instance;

    private Configuracion() {
        Properties prop = new Properties();
        try {
            prop.load(new FileReader("config/alquilervehiculos.config"));
            this.url = prop.getProperty("url");
            this.user = prop.getProperty("user");
            this.password = prop.getProperty("password");

        } catch (IOException e) {
            throw new IllegalArgumentException("Error al leer el archivo de configuracion" + e.getMessage());
        }
    }

    public static Configuracion getInstance() {
        if (instance == null) {
            instance = new Configuracion();
        }

        return instance;
    }

    public String getUrl() {
        return url;
    }

    public String getUser() {
        return user;
    }

    public String getPassword() {
        return password;
    }
}
