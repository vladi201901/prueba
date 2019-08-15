/*
 * PoolConexiones_SQL.java
 *
 * Created on 15 de febrero de 2011, 11:13 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Conexiones;

import Util.UtilFunciones;
import java.sql.*;

/**
 *
 * @author Desarrollo
 */
public class PoolConexiones_SQL {
    static PoolConexiones_SQL pool = null;
    /** Creates a new instance of PoolConexiones_SQL */
    
   public static PoolConexiones_SQL getPoolConexiones(){
        if(pool == null){
            System.out.println("PostDesembolsoPrint-->POOL - Creando el único Pool SQL");
            pool = new PoolConexiones_SQL();
        }
        return pool;
    }
    
    public Connection getConnection() throws SQLException {
        Connection connection = ProveedorSQL2.getConnection();
        return connection;
    }
    
    public void cierraConexion(Connection connection) {
        try{
                connection.close();
        }
        catch(Exception e) {
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->PoolConexiones_SQL->closeConnections() : "+e.getMessage());
        }
    }
}
