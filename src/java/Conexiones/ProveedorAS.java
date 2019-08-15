/*
 * ProveedorAS.java
 *
 * Created on 23 de enero de 2008, 10:44 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Conexiones;

/**
 *
 * @author WLinares
 */

import Dispatchers.UtilFunciones;
import java.sql.Connection;
import java.sql.DriverManager;

public class ProveedorAS {
    
    /** Creates a new instance of ProveedorAS */
    public ProveedorAS() {
    }
    
    public static Connection getConnection()
    {
        Connection con = null;
        try
        {
            //Class.forName("com.ibm.as400.access.AS400JDBCDriver");
            Class.forName(UtilFunciones.getParametro("DriverClass"));
    
//                          IBM - Produccion
//            String url = "jdbc:as400://10.14.1.14";                            
//            con = DriverManager.getConnection(url, "AGRWEB4", "AGRTOMCAT");  
            
//                          Produccion
//            String url = "jdbc:as400://10.14.1.2";                            
//            con = DriverManager.getConnection(url, "AGRWEB4", "AGRTOMCAT");  
            
//                          Desarrollo
            //String url = "jdbc:as400://10.14.1.4";                           
            String url = UtilFunciones.getParametro("DriverURL");
            String usuario = UtilFunciones.getParametro("usuarioDB");
            String password = UtilFunciones.getParametro("claveBD");
            con = DriverManager.getConnection(url, usuario, password);
        }
        catch(Exception e)
        {
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->ProveedorAS->getConnection() : "+e.getMessage());
            e.printStackTrace();
        }
        return con;
    }
    
}
