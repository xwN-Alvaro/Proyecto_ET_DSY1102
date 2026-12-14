package com.example.centrohidraulico_et.repository;

import com.example.centrohidraulico_et.dao.CentroMysqlDao;
import com.example.centrohidraulico_et.dao.PersistenciaException;
import com.example.centrohidraulico_et.model.*;

import java.util.ArrayList;
import java.util.List;

public class ComponenteRepository {
    private final CentroMysqlDao dao = new CentroMysqlDao();
    private final List<ComponenteHidraulico> componentes = new ArrayList<>();

    public void cargar() throws PersistenciaException {
        componentes.clear();
        componentes.addAll(dao.obtenerTodos());
    }

    public List<ComponenteHidraulico> listar() {
        return new ArrayList<>(componentes);
    }

    public void guardar() {
        List<Cremallera> cremalleras = new ArrayList<>();
        List<CajaDireccion> cajas = new ArrayList<>();
        List<BombaHidraulica> bombas = new ArrayList<>();

        for (ComponenteHidraulico componente : componentes) {
            if (componente instanceof Cremallera) {
                cremalleras.add((Cremallera) componente);
            } else if (componente instanceof CajaDireccion) {
                cajas.add((CajaDireccion) componente);
            } else if (componente instanceof BombaHidraulica) {
                bombas.add((BombaHidraulica) componente);
            }
        }
    }

    public void agregar(ComponenteHidraulico componente) throws PersistenciaException {
        dao.insertar(componente);
        cargar();
    }

    public void eliminar(ComponenteHidraulico componente) throws PersistenciaException {
        dao.eliminar(componente.getCodigo());
        cargar();
    }

    public void editar(ComponenteHidraulico componente) throws PersistenciaException {
        dao.actualizar(componente);
        cargar();
    }
}
