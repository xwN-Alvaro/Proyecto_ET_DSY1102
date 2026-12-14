package com.example.centrohidraulico_et.dao;

import com.example.centrohidraulico_et.model.ComponenteHidraulico;
import java.sql.SQLException;
import java.util.List;

public interface ComponenteDAO {

    List<ComponenteHidraulico> obtenerTodos() throws PersistenciaException, SQLException;

    void insertar(ComponenteHidraulico componente) throws PersistenciaException;

    void actualizar(ComponenteHidraulico componente) throws PersistenciaException;

    void eliminar(String codigo) throws PersistenciaException;
}
