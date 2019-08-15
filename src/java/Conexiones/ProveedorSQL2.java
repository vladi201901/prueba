/*
 * ProveedorSQL2.java
 *
 * Created on 12 de marzo de 2009, 05:59 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Conexiones;

/**
 *
 * @author Desarrollo
 */
import java.sql.*;
import Util.UtilFunciones;

public class ProveedorSQL2 {
    
    /** Creates a new instance of ProveedorSQL2 */
    public ProveedorSQL2() {
    }
    
    public static Connection getConnection()
    {
        Connection conexion = null;
        try
        {
//                          Contingencia
//            String urlBD = "jdbc:inetdae:172.20.1.103:1433?database=Asist_Operativos";
//            String usuario = "sa";
//            String password = "compaq"; 
            
//                          IBM - Produccion
//            String urlBD = "jdbc:inetdae:172.20.1.113:1433?database=Asist_Operativos";
//            String usuario = "MenuWeb";
//            String password = "tomcatweb123";  
            
            Class.forName(UtilFunciones.getParametro("DriverClass_SQL"));
            String urlBD = UtilFunciones.getParametro("DriverURL_SQL");
            String usuario = UtilFunciones.getParametro("usuarioDB_SQL");
            String password = UtilFunciones.getParametro("claveBD_SQL"); 
            
//                          Produccion
//            String urlBD = "jdbc:inetdae:AGR-SQL:1433?database=Asist_Operativos";
//            String usuario = "MenuWeb";
//            String password = "tomcatweb123";   
            
           
            
//            Class.forName("com.inet.tds.TdsDriver");
            conexion = DriverManager.getConnection(urlBD,usuario,password);
        }
        catch(Exception e)
        {
            e.printStackTrace();
        }
        return conexion;
    }
}
