/*
 * ProveedorSQL.java
 *
 * Created on 26 de noviembre de 2008, 10:19 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Conexiones;

/**
 *
 * @author WLinares
 */
import java.sql.*;

public class ProveedorSQL {
    
    /** Creates a new instance of ProveedorSQL */
    public ProveedorSQL() {
    }  
    
    public static Connection getConnection()
    {
        Connection conexion = null;
        try
        {

//		              Produccion - Nuevo
            String urlBD = "jdbc:inetdae:172.20.1.225:1433?database=DBAgr";
            String usuario = "AgrAppWeb";
            String password = "WebAppWeb1234*";  
            
//                          Produccion - Antiguo
//            String urlBD = "jdbc:inetdae:AGR-SQL:1433?database=MenuWeb";
//            String usuario = "MenuWeb";
//            String password = "tomcatweb123";   
            
//                          Desarrollo
//            String urlBD = "jdbc:inetdae:41.50.1.103:1433?database=DBAgr";            
//            String usuario = "AgrAccess";
//            String password = "AgrAccess"; 
            
//                          Calidad
//            String urlBD = "jdbc:inetdae:172.20.1.169:1433?database=DBAgr";            
//            String usuario = "AGRSQL";
//            String password = "Agro2019"; 
            
            
            Class.forName("com.inet.tds.TdsDriver");
            conexion = DriverManager.getConnection(urlBD,usuario,password);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return conexion;
    }
}
