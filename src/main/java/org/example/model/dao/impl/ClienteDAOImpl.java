package org.example.model.dao.impl;

import org.example.configuration.ConexionMariaDB;
import org.example.model.dao.ClienteDAO;
import org.example.model.entity.ClienteDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAOImpl implements ClienteDAO {
    private Connection connection;
    private AlquilerDAOImpl alquiler;

    private String sqlDELETE = "DELETE FROM cliente WHERE id = ?";
    private String sqlUPDATE = "UPDATE cliente SET nombre = ?, apellidos = ? WHERE id = ?";
    private String sqlSELECTbyID = "SELECT id, nombre, apellidos FROM cliente WHERE id = ?";
    private String sqlSELECTALL = "SELECT id, nombre, apellidos FROM cliente";
    private String sqlINSERT = "INSERT INTO cliente (nombre, apellidos) VALUES (?, ?)";

    public ClienteDAOImpl() {
        this.connection = ConexionMariaDB.getInstance().getConnection();
        this.alquiler = new AlquilerDAOImpl(this.connection);
    }

    @Override
    public boolean addCliente(ClienteDTO cliente) {
        boolean ingresado = false;
        try(PreparedStatement ps = connection.prepareStatement(sqlINSERT, PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ingresado = ps.executeUpdate()==1;
            if(ingresado){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    cliente.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar el cliente: " + e.getMessage());
        }

        return ingresado;
    }

    @Override
    public ClienteDTO getCliente(int id) {
        ClienteDTO cliente = null;
        try(PreparedStatement ps = connection.prepareStatement(sqlSELECTbyID)){
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                cliente = new ClienteDTO(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellidos")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar el cliente: " + e.getMessage());
        }

        return cliente;
    }

    @Override
    public List<ClienteDTO> getAllClientes() {
        List<ClienteDTO> lista = new  ArrayList<>();
        try(Statement stmt = connection.createStatement()){
            ResultSet rs = stmt.executeQuery(sqlSELECTALL);
            while(rs.next()){
                ClienteDTO cliente = new ClienteDTO(
                        rs.getInt("id"), rs.getString("nombre"), rs.getString("apellidos")
                );

                lista.add(cliente);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener los clientes " + e.getMessage());
        }
        return lista;
    }

    @Override
    public boolean updateCliente(ClienteDTO cliente) {
        boolean update = false;
        try(PreparedStatement ps = connection.prepareStatement(sqlUPDATE)){
            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setInt(3, cliente.getId());
            update = ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el cliente: " + e.getMessage());
        }

        return update;
    }

    @Override
    public boolean deleteCliente(int id) {
        boolean eliminado = false;
        try{
            connection.setAutoCommit(false);
            alquiler.deleteAlquilerPorCliente(id);
            try (PreparedStatement ps2 = connection.prepareStatement(sqlDELETE)) {
                ps2.setInt(1, id);
                eliminado = ps2.executeUpdate() == 1;
                connection.commit();
            }
        } catch (SQLException ex) {
            System.err.println("Error al eliminar el cliente: " + ex.getMessage());
            try{
                connection.rollback();
            }catch(SQLException e){
                System.err.println("Error al realizar rollback: " + e.getMessage());
            }
        }finally{
            try {
                connection.setAutoCommit(true);
            } catch (SQLException e) {
                System.err.println("Error al restaurar autoCommit: " + e.getMessage());
            }
        }

        return eliminado;
    }
}
