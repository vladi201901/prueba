/*
 * PoolConexiones.java
 *
 */

package Conexiones;

/**
 * @author Yaddif Medina Chara
 * Global Code Perú
 */
//import agrobanco.Dispatchers.Proveedor;
import Dispatchers.UtilFunciones;
import java.sql.*;
import java.util.*;
import java.io.*;
import java.sql.Connection;

public class PoolConexiones {

    static PoolConexiones pool = null;

    public static PoolConexiones getPoolConexiones(){
        if(pool == null){
            System.out.println("PostDesembolsoPrint-->POOL - Creando el único Pool");
            pool = new PoolConexiones();
        }
        return pool;
    }
    
    public Connection getConnection() throws SQLException {
        Connection connection = ProveedorAS.getConnection();
        return connection;
    }
    
    public void cierraConexion(Connection connection) {
        try{
                connection.close();
        }
        catch(Exception e) {
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->PoolConexiones->closeConnections() : "+e.getMessage());
        }
    }

}