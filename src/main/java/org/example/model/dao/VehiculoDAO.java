package org.example.model.dao;

import org.example.model.entity.VehiculoDTO;

import java.util.List;

public interface VehiculoDAO {
    boolean addVehiculo(VehiculoDTO vehiculoDTO);
    VehiculoDTO getVehiculoById(int id);
    List<VehiculoDTO> getAllVehiculos();
    boolean updateVehiculo(VehiculoDTO vehiculoDTO);
    boolean deleteVehiculo(int id);
    void deleteVehiculoPorCategoria(int idCategoria);
}
