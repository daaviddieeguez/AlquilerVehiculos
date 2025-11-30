package org.example.model.entity;

import java.sql.Date;
import java.time.LocalDateTime;

public class AlquilerDTO {
    private int idAlquiler;
    private int idVehiculo;
    private int idCliente;
    private LocalDateTime fechaContrato;

    public AlquilerDTO(int idAlquiler, int idVehiculo, int idCliente, LocalDateTime fechaContrato) {
        this.idAlquiler = idAlquiler;
        this.idVehiculo = idVehiculo;
        this.idCliente = idCliente;
        this.fechaContrato = fechaContrato;
    }

    public AlquilerDTO(int idVehiculo, int idCliente) {
        this.idVehiculo = idVehiculo;
        this.idCliente = idCliente;
        this.fechaContrato = LocalDateTime.now();
    }

    public int getIdAlquiler() {
        return idAlquiler;
    }

    public void setIdAlquiler(int idAlquiler) {
        this.idAlquiler = idAlquiler;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public LocalDateTime getFechaContrato() {
        return fechaContrato;
    }

    public void setFechaContrato(LocalDateTime fechaContrato) {
        this.fechaContrato = fechaContrato;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    @Override
    public String toString() {
        return "Id alquiler: "+idAlquiler+". Id vehiculo: "+idVehiculo+". Id cliente: "+idCliente+". Fecha de contrato: "+fechaContrato+".";
    }
}
