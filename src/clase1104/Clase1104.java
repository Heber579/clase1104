/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package clase1104;
import CRUDs.CrudCliente;
import POJOs.Cliente;

/**
 *
 * @author juanh
 */
public class Clase1104 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
//++++++++++++CODIGO PARA GUARDAR+++++++++++++++
//        Cliente cliente=new Cliente();
//        cliente.setNombreCliente("aa");
//        cliente.setApellidoCliente("prueba");
//        
//        CrudCliente crudCliente=new CrudCliente();
//        crudCliente.guardarDato(cliente);
   
//++++++++++++CODIGO PARA MODIFICAR++++++++++++
//        Cliente cliente=new Cliente();
//        cliente.setNombreCliente("Heber Juan");
//        cliente.setApellidoCliente("Adonias Sebastian");
//        cliente.setDireccionCliente("huehue");
//        cliente.setNitCliente("56559");
//        cliente.setCiudadCliente("Xela");
//        cliente.setTelefonoCliente("6567848");
//        cliente.setCodigoCliente(14);
//        
//        CrudCliente crudCliente=new CrudCliente();
//        crudCliente.modificarDatos(cliente);
     
//+++++++++++CODIGO PARA ELIMINAR+++++++++++++
//        Cliente cliente=new Cliente();
//        cliente.setCodigoCliente(1);
//        
//        CrudCliente crudCliente=new CrudCliente();
//        crudCliente.eliminarDatos(cliente);

//+++++++++++CODIGO PARA ANULAR+++++++++++++++
        Cliente cliente=new Cliente();
        cliente.setCodigoCliente(2);
        
        CrudCliente crudCliente=new CrudCliente();
        crudCliente.anularDatos(cliente);
    }
    
}
