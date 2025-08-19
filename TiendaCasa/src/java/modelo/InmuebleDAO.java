/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Titi
 */
public class InmuebleDAO {
    Conexion cn = new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    int resp;
    
    
    public List listar() {
        String sql = "call sp_ListarInmueble()";
        List<Inmueble> listaInmueble = new ArrayList<>();
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Inmueble c = new Inmueble();
                c.setCodigoInmueble(rs.getInt(1));
                c.setNombreProducto(rs.getString(2));
                c.setDescripcion(rs.getString(3));
                c.setDireccion(rs.getString(4));
                c.setEstado(rs.getString(5));
                listaInmueble.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listaInmueble;
    }
    
    
    public int agregar(Inmueble cli) {
        String sql = "call sp_AgregarCliente(?,?,?,?)";
        try {
            con = cn.Conexion();
            ps = con.prepareStatement(sql);
                cli.setNombreProducto(rs.getString(1));
                cli.setDescripcion(rs.getString(2));
                cli.setDireccion(rs.getString(3));
                cli.setEstado(rs.getString(4));
            resp = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }
    
}
