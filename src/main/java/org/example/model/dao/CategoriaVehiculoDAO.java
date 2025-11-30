package org.example.model.dao;

import org.example.model.entity.CategoriaVehiculoDTO;

import java.util.List;

public interface CategoriaVehiculoDAO {
    boolean addCategoriaVehiculo(CategoriaVehiculoDTO categoriaVehiculo);
    CategoriaVehiculoDTO getCategoriaVehiculo(int id);
    List<CategoriaVehiculoDTO> getAllCategoriaVehiculo();
    boolean updateCategoriaVehiculo(CategoriaVehiculoDTO categoriaVehiculo);
    boolean deleteCategoriaVehiculo(int id);
}
