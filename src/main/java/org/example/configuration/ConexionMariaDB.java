package org.example.configuration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionMariaDB {
    private static ConexionMariaDB instance;
    private Connection connection;

    private ConexionMariaDB() {
        Configuracion config = Configuracion.getInstance();
        try {
            this.connection = DriverManager.getConnection(config.getUrl(),config.getUser(),config.getPassword());
        } catch (SQLException e) {
            throw new IllegalArgumentException("Error al conectarse a la base de datos. "+e.getMessage());
        }
    }

    public static ConexionMariaDB getInstance() {
        if (instance == null) {
            instance = new ConexionMariaDB();
        }

        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
}
