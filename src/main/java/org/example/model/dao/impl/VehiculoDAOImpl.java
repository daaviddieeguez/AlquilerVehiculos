package org.example.model.dao.impl;

import org.example.configuration.ConexionMariaDB;
import org.example.model.dao.VehiculoDAO;
import org.example.model.entity.CategoriaVehiculoDTO;
import org.example.model.entity.VehiculoDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOImpl implements VehiculoDAO {
    private Connection connection;
    private AlquilerDAOImpl alquiler;

    public VehiculoDAOImpl() {
        this.connection = ConexionMariaDB.getInstance().getConnection();
        this.alquiler = new AlquilerDAOImpl(this.connection);
    }

    public VehiculoDAOImpl(Connection connection) {
        this.connection = connection;
        this.alquiler = new AlquilerDAOImpl(this.connection);
    }

    @Override
    public boolean addVehiculo(VehiculoDTO vehiculo) {
        boolean ingresado = false;

        String sqlINSERT = "INSERT INTO vehiculo (marca, modelo, matricula, categoria)  VALUES (?, ?, ?, ?)";
        try(PreparedStatement ps = connection.prepareStatement(sqlINSERT, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, vehiculo.getMarca());
            ps.setString(2, vehiculo.getModelo());
            ps.setString(3, vehiculo.getMatricula());
            ps.setInt(4, vehiculo.getCategoria());
            ingresado = ps.executeUpdate()==1;
            if(ingresado){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    vehiculo.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar la categoria: " + e.getMessage());
        }

        return ingresado;
    }

    @Override
    public VehiculoDTO getVehiculoById(int id) {
        VehiculoDTO vehiculo = null;
        String sqlSELECTbyID = "SELECT id, marca, modelo, matricula, categoria FROM vehiculo WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlSELECTbyID)){
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                vehiculo = new VehiculoDTO(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("matricula"),
                        rs.getInt("categoria")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar el vehiculo: " + e.getMessage());
        }

        return vehiculo;
    }

    @Override
    public List<VehiculoDTO> getAllVehiculos() {
        List<VehiculoDTO> vehiculos = new ArrayList<>();
        try(Statement stmt = connection.createStatement()){
            String sqlSELECTALL = "SELECT id, marca, modelo, matricula, categoria FROM vehiculo";
            ResultSet rs = stmt.executeQuery(sqlSELECTALL);

            while(rs.next()){
                VehiculoDTO vehiculo = new VehiculoDTO(
                        rs.getInt("id"),
                        rs.getString("marca"),
                        rs.getString("modelo"),
                        rs.getString("matricula"),
                        rs.getInt("categoria")
                );

                vehiculos.add(vehiculo);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener los vehiculos: " + e.getMessage());
        }

        return vehiculos;
    }

    @Override
    public boolean updateVehiculo(VehiculoDTO vehiculo) {
        boolean update = false;

        String sqlUPDATE = "UPDATE vehiculo SET marca = ?, modelo = ?, matricula = ?, categoria = ? WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlUPDATE)){
            ps.setString(1, vehiculo.getMarca());
            ps.setString(2, vehiculo.getModelo());
            ps.setString(3, vehiculo.getMatricula());
            ps.setInt(4, vehiculo.getCategoria());
            update = ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error al actualizar el vehiculo: " + e.getMessage());
        }

        return update;
    }

    @Override
    public boolean deleteVehiculo(int id) {
        String sqlDELETE = "DELETE FROM vehiculo WHERE id = ?";
        boolean eliminado = false;
        try{
            connection.setAutoCommit(false);
            alquiler.deleteAlquilerPorVehiculo(id);
            try (PreparedStatement ps2 = connection.prepareStatement(sqlDELETE)) {
                ps2.setInt(1, id);
                eliminado = ps2.executeUpdate() == 1;
                connection.commit();
            }
        } catch (SQLException ex) {
            System.err.println("Error al eliminar el vehiculo: " + ex.getMessage());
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

    @Override
    public void deleteVehiculoPorCategoria(int idCategoria) {
        String sqlDELETE = "DELETE FROM vehiculo WHERE categoria = ?";
        try (PreparedStatement ps = connection.prepareStatement(sqlDELETE)) {
            ps.setInt(1, idCategoria);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al eliminar el vehiculo asociado: " + e.getMessage());
        }
    }
}
