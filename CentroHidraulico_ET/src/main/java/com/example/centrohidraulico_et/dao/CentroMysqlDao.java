package com.example.centrohidraulico_et.dao;

import com.example.centrohidraulico_et.conexion.ConexionET;
import com.example.centrohidraulico_et.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CentroMysqlDao implements ComponenteDAO {

    @Override
    public List<ComponenteHidraulico> obtenerTodos() throws PersistenciaException {
        List<ComponenteHidraulico> componentes = new ArrayList<>();
        String sql = "SELECT * FROM componente_hidraulico";

        try (Connection con = ConexionET.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String tipo = rs.getString("tipo_componente");
                Cliente cliente = new Cliente(
                        rs.getString("rut_cliente"),
                        rs.getString("nombre_cliente"),
                        rs.getString("telefono_cliente")
                );

                ComponenteHidraulico componente;
                if (Cremallera.TIPO_NOMBRE.equalsIgnoreCase(tipo) || "CREMALLERA".equalsIgnoreCase(tipo)) {
                    componente = new Cremallera(
                            rs.getInt("anio_modelo"),
                            rs.getString("codigo"),
                            rs.getBoolean("con_iva"),
                            rs.getString("estado"),
                            rs.getString("marca_vehiculo"),
                            rs.getString("tipo_aceite"),
                            rs.getInt("cantidad_piezas"),
                            rs.getBoolean("caracteristica_extra"),
                            cliente
                    );
                } else if (CajaDireccion.TIPO_NOMBRE.equalsIgnoreCase(tipo) || "CAJA".equalsIgnoreCase(tipo)) {
                    componente = new CajaDireccion(
                            rs.getInt("anio_modelo"),
                            rs.getString("codigo"),
                            rs.getBoolean("con_iva"),
                            rs.getString("estado"),
                            rs.getString("marca_vehiculo"),
                            rs.getString("tipo_aceite"),
                            rs.getInt("cantidad_piezas"),
                            rs.getBoolean("caracteristica_extra"),
                            cliente
                    );
                } else {
                    componente = new BombaHidraulica(
                            rs.getInt("anio_modelo"),
                            rs.getString("codigo"),
                            rs.getBoolean("con_iva"),
                            rs.getString("estado"),
                            rs.getString("marca_vehiculo"),
                            rs.getString("tipo_aceite"),
                            rs.getInt("cantidad_piezas"),
                            rs.getBoolean("caracteristica_extra"),
                            cliente
                    );
                }
                componentes.add(componente);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener los componentes desde la base de datos.", e);
        }
        return componentes;
    }

    @Override
    public void insertar(ComponenteHidraulico componente) throws PersistenciaException {
        String sql = "INSERT INTO componente_hidraulico (codigo, tipo_componente, marca_vehiculo, tipo_aceite, anio_modelo, estado, con_iva, cantidad_piezas, caracteristica_extra, rut_cliente, nombre_cliente, telefono_cliente) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = ConexionET.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, componente.getCodigo());
            ps.setString(2, componente.getTipoNombre());
            ps.setString(3, componente.getMarcaVehiculo());
            ps.setString(4, componente.getTipoAceite());
            ps.setInt(5, componente.getAnioModelo());
            ps.setString(6, componente.getEstado());
            ps.setBoolean(7, componente.isConIva());

            if (componente instanceof Cremallera) {
                Cremallera cre = (Cremallera) componente;
                ps.setInt(8, cre.getCantidadRetenes());
                ps.setBoolean(9, cre.isCromado());
            } else if (componente instanceof CajaDireccion) {
                CajaDireccion caj = (CajaDireccion) componente;
                ps.setInt(8, caj.getCantidadRodamientos());
                ps.setBoolean(9, caj.isRectificadoSinfin());
            } else {
                BombaHidraulica bom = (BombaHidraulica) componente;
                ps.setInt(8, bom.getCantidadOrings());
                ps.setBoolean(9, bom.isPulido());
            }

            ps.setString(10, componente.getRutCliente());
            ps.setString(11, componente.getNombreCliente());
            ps.setString(12, componente.getCliente() != null ? componente.getCliente().getTelefono() : "");

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar el componente en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(ComponenteHidraulico componente) throws PersistenciaException {
        String sql = "UPDATE componente_hidraulico SET marca_vehiculo = ?, tipo_aceite = ?, anio_modelo = ?, estado = ?, con_iva = ?, cantidad_piezas = ?, caracteristica_extra = ? WHERE codigo = ?";

        try (Connection con = ConexionET.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, componente.getMarcaVehiculo());
            ps.setString(2, componente.getTipoAceite());
            ps.setInt(3, componente.getAnioModelo());
            ps.setString(4, componente.getEstado());
            ps.setBoolean(5, componente.isConIva());

            if (componente instanceof Cremallera) {
                Cremallera cre = (Cremallera) componente;
                ps.setInt(6, cre.getCantidadRetenes());
                ps.setBoolean(7, cre.isCromado());
            } else if (componente instanceof CajaDireccion) {
                CajaDireccion caj = (CajaDireccion) componente;
                ps.setInt(6, caj.getCantidadRodamientos());
                ps.setBoolean(7, caj.isRectificadoSinfin());
            } else {
                BombaHidraulica bom = (BombaHidraulica) componente;
                ps.setInt(6, bom.getCantidadOrings());
                ps.setBoolean(7, bom.isPulido());
            }

            ps.setString(8, componente.getCodigo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el componente en la base de datos.", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM componente_hidraulico WHERE codigo = ?";

        try (Connection con = ConexionET.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el componente de la base de datos.", e);
        }
    }
}
