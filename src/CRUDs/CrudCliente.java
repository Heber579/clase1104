/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;

import POJOs.Cliente;
import clase1104.Conexion;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author juanh
 */
public class CrudCliente {
    public void guardarDato(Cliente cliente){
        String sql="INSERT INTO cliente (ESTADO,NOMBRE_CLIENTE,APELLIDO_CLIENTE,DIRECCION_CLIENTE,CIUDAD_CLIENTE,NIT_CLIENTE,TELEFONO_CLIENTE) values (?,?,?,?,?,?,?)";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
            
            ps.setBoolean(1, true);
            ps.setString(2, cliente.getNombreCliente());
            ps.setString(3, cliente.getApellidoCliente());
            ps.setString(4, cliente.getDireccionCliente());
            ps.setString(5, cliente.getCiudadCliente());
            ps.setString(6, cliente.getNitCliente());
            ps.setString(7, cliente.getTelefonoCliente());
            ps.execute();
            System.out.println("--REGISTRO INGRESADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL INSERTAR "+e);
        }
    }
    
    public void modificarDatos(Cliente cliente){
        String sql="UPDATE cliente set NOMBRE_CLIENTE=?,APELLIDO_CLIENTE=?,DIRECCION_CLIENTE=?,CIUDAD_CLIENTE=?,NIT_CLIENTE=?,TELEFONO_CLIENTE=? WHERE CODIGO_CLIENTE=?";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
            
//            ps.setBoolean(1, true);
            ps.setString(1, cliente.getNombreCliente());
            ps.setString(2, cliente.getApellidoCliente());
            ps.setString(3, cliente.getDireccionCliente());
            ps.setString(4, cliente.getCiudadCliente());
            ps.setString(5, cliente.getNitCliente());
            ps.setString(6, cliente.getTelefonoCliente());
            ps.setInt(7, cliente.getCodigoCliente());
            ps.execute();
            System.out.println("--REGISTRO MODIFICADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL MODIFICAR "+e);
        }
    }
    
    public void eliminarDatos(Cliente cliente){
        String sql="DELETE FROM cliente WHERE CODIGO_CLIENTE=?";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
       
            ps.setInt(1, cliente.getCodigoCliente());
            ps.execute();
            System.out.println("--REGISTRO ELIMINADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL ELIMINAR "+e);
        }
    }
    
    public void anularDatos(Cliente cliente){
        String sql="UPDATE cliente SET estado=0 WHERE CODIGO_CLIENTE=?";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
            ){
       
            ps.setInt(1, cliente.getCodigoCliente());
            ps.execute();
            System.out.println("--REGISTRO ANULADO--");
                
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
    }
    
    public List<Cliente>mostrarCliente(){
        List<Cliente>lista=new ArrayList<>();
        String sql="select * from cliente order by CODIGO_CLIENTE desc";
        try (Connection c=Conexion.getConexion();
            PreparedStatement ps=c.prepareStatement(sql);
                ResultSet rs=ps.executeQuery();
            ){
            while(rs.next()){
               Cliente cliente=new Cliente();
               cliente.setCodigoCliente(rs.getInt("CODIGO_CLIENTE"));
               cliente.setNombreCliente(rs.getString("NOMBRE_CLIENTE"));
               cliente.setApellidoCliente(rs.getString("APELLIDO_CLIENTE"));
               cliente.setDireccionCliente(rs.getString("DIRECCION_CLIENTE"));
               cliente.setCiudadCliente(rs.getString("CIUDAD_CLIENTE"));
               cliente.setNitCliente(rs.getString("NIT_CLIENTE"));
               cliente.setTelefonoCliente(rs.getString("TELEFONO_CLIENTE"));
               lista.add(cliente);
               
            }  
            
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
        return lista;
    }
}
