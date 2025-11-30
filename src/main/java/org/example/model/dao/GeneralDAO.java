package org.example.model.dao;

import java.util.List;

public interface GeneralDAO {
    String mostrarQuery(String sql);
    String mostrarQuery(String sql, List<Object> parametros);
    void vaciarTablas();
    void defaultCategorias();
    int ejecutarUpdate(String sql);
    void ejecutarScript(String sql);
}
