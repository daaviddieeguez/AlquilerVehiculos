package org.example.model.dao;

import org.example.model.entity.ClienteDTO;

import java.util.List;

public interface ClienteDAO {
    boolean addCliente(ClienteDTO clienteDTO);
    ClienteDTO getCliente(int id);
    List<ClienteDTO> getAllClientes();
    boolean updateCliente(ClienteDTO clienteDTO);
    boolean deleteCliente(int id);
}
