/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class VendedorDAO {
        Conexion cn= new Conexion();
    Connection con;
    PreparedStatement ps;
    ResultSet rs;
    int resp;
    public List listar(){
        String sql = "call sp_ListarVendedor()";
        List<Vendedor> listaVendedor = new ArrayList<>();
        
        try {
            con = cn.Conexion();
            ps= con.prepareStatement(sql);
            rs= ps.executeQuery();
            
            while (rs.next()) {
                Vendedor prov = new Vendedor();
                
                prov.setCodigoVendedor(rs.getInt(1));
                prov.setNombreVendedor(rs.getString(2));
                prov.setApellido(rs.getString(3));
                prov.setTelefono(rs.getString(4));
                prov.setCorreo(rs.getString(5));

                listaVendedor.add(prov);
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listaVendedor;
    }
     public int agregar(Vendedor cli){
        //Llamar al procedimiento almacenado
        String sql= "call sp_AgregarVendedor(?,?,?,?)";
        
        try {
            //Conectar a la base de datos para preparar la consulta
            con = cn.Conexion();
            ps=con.prepareStatement(sql);
            
            //Los parametros del procedimiento
            ps.setString(1, cli.getNombreVendedor());
            ps.setString(2, cli.getApellido());
            ps.setString(3, cli.getTelefono());
            ps.setString(4, cli.getCorreo());
            resp = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return resp;
    }
}
