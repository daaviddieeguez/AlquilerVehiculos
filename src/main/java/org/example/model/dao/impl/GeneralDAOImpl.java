package org.example.model.dao.impl;

import org.example.configuration.ConexionMariaDB;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.List;

public class GeneralDAOImpl {
    private Connection connection;

    public GeneralDAOImpl() {
        this.connection = ConexionMariaDB.getInstance().getConnection();
    }

    public String mostrarQuery(String sql) {
        StringBuilder resultado = new StringBuilder();
        try(Statement stmt = this.connection.createStatement()){
            ResultSet rs = stmt.executeQuery(sql);
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                resultado.append(String.format("%-20s", metaData.getColumnName(i).toUpperCase()));
            }
            resultado.append("\n");

            while (rs.next()) {
                for (int i = 1; i <= columnCount; i++) {
                    String valorCelda = rs.getString(i);
                    resultado.append(String.format("%-19s ", valorCelda));
                }
                resultado.append("\n");
            }

        } catch (SQLException e) {
            resultado.append("Error SQL al ejecutar la consulta: ").append(e.getMessage());
        }

        return resultado.toString();
    }

    public String mostrarQuery(String sql, List<Object> parametros) {
        StringBuilder resultado = new StringBuilder();
        try (PreparedStatement ps = connection.prepareStatement(sql)) {

            for (int i = 0; i < parametros.size(); i++) {
                ps.setObject(i + 1, parametros.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();
                int cols = meta.getColumnCount();
                for (int i = 1; i <= cols; i++) {
                    resultado.append(String.format("%-20s\t", meta.getColumnName(i).toUpperCase()));
                }
                resultado.append("\n");
                while (rs.next()) {
                    for (int i = 1; i <= cols; i++) {
                        resultado.append(String.format("%-20s\t", rs.getString(i)));
                    }
                    resultado.append("\n");
                }
            }

        } catch (Exception e) {
            resultado.append("Error ejecutando query con parámetros: ").append(e.getMessage());
        }
        return resultado.toString();
    }

    public void vaciarTablas() {
        final String[] TABLAS_A_VACIAR = {
                "DELETE FROM alquiler",
                "DELETE FROM vehiculo",
                "DELETE FROM cliente",
                "DELETE FROM categoria_vehiculo",
        };

        for(String sql : TABLAS_A_VACIAR){
            ejecutarUpdate(sql);
        }
    }

    public void defaultCategorias() {
        ejecutarUpdate("DELETE FROM categoria_vehiculo");

        String[] INSERTS = {
                "INSERT INTO categoria_vehiculo VALUES (1,'Económico')",
                "INSERT INTO categoria_vehiculo VALUES (2,'Compacto')",
                "INSERT INTO categoria_vehiculo VALUES (3,'SUV')",
                "INSERT INTO categoria_vehiculo VALUES (4,'Pickup')",
                "INSERT INTO categoria_vehiculo VALUES (5,'Limusina')",
                "INSERT INTO categoria_vehiculo VALUES (6,'Deportivo')",
                "INSERT INTO categoria_vehiculo VALUES (7,'Furgoneta')",
                "INSERT INTO categoria_vehiculo VALUES (8,'Híbrido')",
                "INSERT INTO categoria_vehiculo VALUES (9,'Eléctrico')",
        };

        for(String sql : INSERTS){
            ejecutarUpdate(sql);
        }
    }

    public int ejecutarUpdate(String sql) {
        int filasAfectadas = -1;
        Connection connection = ConexionMariaDB.getInstance().getConnection();
        try(Statement stmt = connection.createStatement()) {

            filasAfectadas = stmt.executeUpdate(sql);

        } catch (SQLException e) {
            System.err.println("Error al ejecutara update: " + e.getMessage());
        }

        return filasAfectadas;
    }

    public void ejecutarScript(String sql) {
        vaciarTablas();
        Connection connection = ConexionMariaDB.getInstance().getConnection();
        try (Statement statement = connection.createStatement()){
            connection.setAutoCommit(false);
            StringBuilder contenidoScript = new StringBuilder();
            try (BufferedReader br = new BufferedReader(new FileReader(sql))) {
                String linea;
                while ((linea = br.readLine()) != null)
                    contenidoScript.append(linea).append("\n");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }

            statement.execute(contenidoScript.toString());
            connection.commit();
        } catch (Exception e) {
            System.err.println("Error al ejecutar script: " + e.getMessage());
            try {
                connection.rollback();
            } catch (SQLException ex) {
                System.err.println("Error al ejecutar script: " + ex.getMessage());
            }
        } finally {
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Error al ejecutar script: " + e.getMessage());
            }
        }
    }
}
