package org.example.model.dao.impl;

import org.example.configuration.ConexionMariaDB;
import org.example.model.dao.AlquilerDAO;
import org.example.model.entity.AlquilerDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAOImpl implements AlquilerDAO {
    private Connection connection;

    public AlquilerDAOImpl() {
        this.connection = ConexionMariaDB.getInstance().getConnection();
    }

    public AlquilerDAOImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public boolean addAlquiler(AlquilerDTO alquiler) {
        boolean ingresado = false;

        String sqlINSERT = "INSERT INTO alquiler (idVehiculo, idCliente, fechaContrato) VALUES (?, ?, ?)";
        try(PreparedStatement ps = connection.prepareStatement(sqlINSERT, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, alquiler.getIdVehiculo());
            ps.setInt(2, alquiler.getIdCliente());
            ps.setObject(3, alquiler.getFechaContrato());
            ingresado = ps.executeUpdate()==1;
            if(ingresado){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    alquiler.setIdAlquiler(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar el alquiler: " + e.getMessage());
        }

        return ingresado;
    }

    @Override
    public AlquilerDTO getAlquiler(int id) {
        AlquilerDTO alquiler = null;
        String sqlSELECTbyID = "SELECT idAlquiler, idVehiculo, idCliente, fechaContrato FROM alquiler WHERE idAlquiler = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlSELECTbyID)){
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                alquiler = new AlquilerDTO(
                        rs.getInt("idAlquiler"),
                        rs.getInt("idVehiculo"),
                        rs.getInt("idCliente"),
                        rs.getTimestamp("fechaContrato").toLocalDateTime()
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar el alquiler: " + e.getMessage());
        }

        return alquiler;
    }

    @Override
    public List<AlquilerDTO> getAllAlquileres() {
        List<AlquilerDTO> alquileres = new ArrayList<>();
        try(Statement stmt = connection.createStatement()){
            String sqlSELECTALL = "SELECT idAlquiler, idVehiculo, idCliente, fechaContrato FROM alquiler";
            ResultSet rs = stmt.executeQuery(sqlSELECTALL);

            while(rs.next()){
                AlquilerDTO alquiler = new AlquilerDTO(
                        rs.getInt("idAlquiler"),
                        rs.getInt("idVehiculo"),
                        rs.getInt("idCliente"),
                        rs.getTimestamp("fechaContrato").toLocalDateTime()
                );

                alquileres.add(alquiler);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener los alquileres: " + e.getMessage());
        }

        return alquileres;
    }

    @Override
    public boolean updateAlquiler(AlquilerDTO alquiler) {
        boolean update = false;

        String sqlUPDATE = "UPDATE alquiler SET idVehiculo = ?, idCliente = ?, fechaContrato = ? WHERE idAlquiler = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlUPDATE)){
            ps.setInt(1, alquiler.getIdVehiculo());
            ps.setInt(2, alquiler.getIdCliente());
            ps.setObject(3, alquiler.getFechaContrato());
            ps.setInt(4, alquiler.getIdAlquiler());
            update = ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el alquiler: " + e.getMessage());
        }

        return update;
    }

    @Override
    public boolean deleteAlquiler(int id) {
        boolean eliminado = false;
        String sqlDELETE = "DELETE FROM alquiler WHERE idAlquiler = ?";
        try (PreparedStatement ps = connection.prepareStatement(sqlDELETE)) {
            ps.setInt(1, id);

            eliminado = ps.executeUpdate()==1;
        } catch (SQLException ex) {
            System.err.println("Error al eliminar el alquiler: " + ex.getMessage());
        }

        return eliminado;
    }

    @Override
    public void deleteAlquilerPorCliente(int idCliente){
        String sqlDELETE = "DELETE FROM alquiler WHERE idCliente = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlDELETE)) {
            ps.setInt(1, idCliente);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar el alquiler asociado: " + e.getMessage());
        }
    }

    @Override
    public void deleteAlquilerPorVehiculo(int idVehiculo){
        String sqlDELETE = "DELETE FROM alquiler WHERE idVehiculo = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlDELETE)) {
            ps.setInt(1, idVehiculo);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar el alquiler asociado: " + e.getMessage());
        }
    }

}
