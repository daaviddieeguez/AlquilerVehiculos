package org.example.model.dao.impl;

import org.example.configuration.ConexionMariaDB;
import org.example.model.dao.CategoriaVehiculoDAO;
import org.example.model.entity.CategoriaVehiculoDTO;
import org.example.model.entity.VehiculoDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategoriaVehiculoDAOImpl implements CategoriaVehiculoDAO {
    private Connection connection;
    private VehiculoDAOImpl vehiculo;

    public CategoriaVehiculoDAOImpl() {
        this.connection = ConexionMariaDB.getInstance().getConnection();
        this.vehiculo = new VehiculoDAOImpl(this.connection);
    }

    @Override
    public boolean addCategoriaVehiculo(CategoriaVehiculoDTO categoriaVehiculo) {
        boolean ingresado = false;

        String sqlINSERT = "INSERT INTO categoria_vehiculo (nombre) VALUES (?)";
        try(PreparedStatement ps = connection.prepareStatement(sqlINSERT, PreparedStatement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, categoriaVehiculo.getNombre());
            ingresado = ps.executeUpdate()==1;
            if(ingresado){
                ResultSet rs = ps.getGeneratedKeys();
                if(rs.next()){
                    categoriaVehiculo.setId(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al insertar la categoria: " + e.getMessage());
        }

        return ingresado;
    }

    @Override
    public CategoriaVehiculoDTO getCategoriaVehiculo(int id) {
        CategoriaVehiculoDTO categoria = null;
        String sqlSELECTbyID = "SELECT id, nombre FROM categoria_vehiculo WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlSELECTbyID)){
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                categoria = new CategoriaVehiculoDTO(
                    rs.getInt("id"),
                    rs.getString("nombre")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error al consultar la categoria: " + e.getMessage());
        }

        return categoria;
    }

    @Override
    public List<CategoriaVehiculoDTO> getAllCategoriaVehiculo() {
        List<CategoriaVehiculoDTO> categorias = new ArrayList<>();
        try(Statement stmt = connection.createStatement()){
            String sqlSELECTALL = "SELECT id, nombre FROM categoria_vehiculo";
            ResultSet rs = stmt.executeQuery(sqlSELECTALL);

            while(rs.next()){
                CategoriaVehiculoDTO categoria = new CategoriaVehiculoDTO(
                        rs.getInt("id"),
                        rs.getString("nombre")
                );

                categorias.add(categoria);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener las categorias: " + e.getMessage());
        }

        return categorias;
    }

    @Override
    public boolean updateCategoriaVehiculo(CategoriaVehiculoDTO categoriaVehiculo) {
        boolean update = false;

        String sqlUPDATE = "UPDATE categoria_vehiculo SET nombre = ? WHERE id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sqlUPDATE)){
            ps.setString(1, categoriaVehiculo.getNombre());
            ps.setInt(2, categoriaVehiculo.getId());
            update = ps.executeUpdate() == 1;
        } catch (SQLException e) {
            System.err.println("Error al actualizar la categoria: " + e.getMessage());
        }

        return update;
    }

    @Override
    public boolean deleteCategoriaVehiculo(int id) {
        String sqlDELETE = "DELETE FROM categoria_vehiculo WHERE id = ?";
        boolean eliminado = false;
        try{
            connection.setAutoCommit(false);
            vehiculo.deleteVehiculoPorCategoria(id);
            try (PreparedStatement ps2 = connection.prepareStatement(sqlDELETE)) {
                ps2.setInt(1, id);
                eliminado = ps2.executeUpdate() == 1;
                connection.commit();
            }
        } catch (SQLException ex) {
            System.err.println("Error al eliminar la categoría: " + ex.getMessage());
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
