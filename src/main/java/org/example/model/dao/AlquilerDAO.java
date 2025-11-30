package org.example.model.dao;

import org.example.model.entity.AlquilerDTO;

import java.util.List;

public interface AlquilerDAO {
    boolean addAlquiler(AlquilerDTO alquiler);
    AlquilerDTO getAlquiler(int id);
    List<AlquilerDTO> getAllAlquileres();
    boolean updateAlquiler(AlquilerDTO alquiler);
    boolean deleteAlquiler(int id);
    void deleteAlquilerPorCliente(int idCliente);
    void deleteAlquilerPorVehiculo(int idVehiculo);
}
