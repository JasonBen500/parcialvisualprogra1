/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CRUDs;

import POJOs.CitaMedica;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import procedimientosparcial.ConexionCita;

/**
 *
 * @author benny
 */
public class CrudCitaMedica {
    
    public void GuardarDatos(CitaMedica citamedica){
        String sql="INSERT INTO cita_medica_10 (ID_CITA_MEDICA_10,ESTADO_10,NOMBRE_10,DIRECCION_10,PUESTO_10) values (?,?,?,?,?)";
        try(Connection c=ConexionCita.getConexion();
              PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, citamedica.getIdCita());
            ps.setBoolean(2, true);
            ps.setString(3, citamedica.getNombre());
            ps.setString(4, citamedica.getDireccion());
            ps.setString(5, citamedica.getPuesto());
            ps.execute();
            System.out.println("+++++REGISTRO INGRESADO+++++");
            
        }catch(SQLException e){
            System.out.println("ERROR AL INSERTAR "+e);
        }
    }
    
    
    public void ModificarDatos(CitaMedica citamedica){
        String sql="UPDATE cita_medica_10 SET NOMBRE_10=?,ID_CITA_MEDICA_10=?,DIRECCION_10=?,PUESTO_10=?";
        try(Connection c=ConexionCita.getConexion();
              PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, citamedica.getIdCita());
            ps.setString(2, citamedica.getNombre());
            ps.setString(3, citamedica.getDireccion());
            ps.setString(4, citamedica.getPuesto());
            ps.execute();
            System.out.println("+++++REGISTRO MODIFICADO+++++");
            
        }catch(SQLException e){
            System.out.println("ERROR AL MODIFICAR "+e);
        }
    }
    
    
    public void AnularDatos(CitaMedica citamedica){
        String sql="UPDATE cita_medica_10 SET estado=0 WHERE ID_CITA_MEDICA_10=?";
        try (Connection c=ConexionCita.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, citamedica.getIdCita());
            ps.execute();
            System.out.println("--REGISTRO ANULADO--");
            
        }catch(SQLException e){
            System.out.println("ERROR AL ANULAR "+e);
        }
    }
    
    
    public void EliminarDatos(CitaMedica citamedica){
        String sql="DELETE FROM cita_medica_10 WHERE ID_CITA_MEDICA_10=?";
        try(Connection c=ConexionCita.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ){
            ps.setInt(1, citamedica.getIdCita());
            ps.execute();
            System.out.println("---REGISTRO ELIMINADO---");
        }catch(SQLException e){
            System.out.println("--ERROR AL ELIMINAR--");
        }
    }
    
    public List<CitaMedica>MostrarCitaMedica(){
        List<CitaMedica>lista=new ArrayList<>();
        String sql="SELECT * FROM cita_medica_10 ORDER BY ID_CITA_MEDICA_10 desc";
        try(Connection c=ConexionCita.getConexion();
                PreparedStatement ps=c.prepareStatement(sql);
                ResultSet rs=ps.executeQuery();
                ){
            while(rs.next()){
                CitaMedica citamedica=new CitaMedica();
                citamedica.setIdCita(rs.getInt("ID_CITA_MEDICA_10"));
                citamedica.setNombre(rs.getString("NOMBRE_10"));
                citamedica.setDireccion(rs.getString("DIRECCION_10"));
                citamedica.setPuesto(rs.getString("PUESTO_10"));
                lista.add(citamedica);
            }
            System.out.println("MOSTRANDO DATOS...");
        }catch(SQLException e){
            System.out.println("--ERROR AL MOSTRAR--"+e);
        }
        return lista;
    }
    
}
