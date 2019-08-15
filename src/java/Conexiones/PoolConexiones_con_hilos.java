///*
// * PoolConexiones.java
// *
// */
//
package Conexiones;
//
///**
// * @author Yaddif Medina Chara
// * Global Code Perú
// */
////import agrobanco.Dispatchers.Proveedor;
//import Dispatchers.UtilFunciones;
//import java.sql.*;
//import java.util.*;
//import java.io.*;
//import java.sql.Connection;
//
//public class PoolConexiones implements Runnable {
//
//    static PoolConexiones pool = null;
//
//    private int maxConnections;
//    private boolean waitIfBusy;
//    private Vector availableConnections, busyConnections;
//    private boolean connectionPending = false;
//    
//    //Constructor
//    public PoolConexiones() {
//        System.out.println("Llamando al constructor del Pool");
//        maxConnections = 
//                Integer.valueOf(UtilFunciones.getParametro("Numero_maximo_conexiones_BD")).intValue();
//        waitIfBusy = true;
//        int initialConnections = 
//                Integer.valueOf(UtilFunciones.getParametro("Numero_minimo_conexiones_BD")).intValue();
//        availableConnections = new Vector(initialConnections);
//        busyConnections = new Vector();
//        for(int i=0; i<initialConnections; i++) {
//            try {
//                availableConnections.addElement( ProveedorAS.getConnection() );
//            } catch (Exception e) {
//                System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb->PoolConexiones->Contructor() : "+e.getMessage());
//            }
//        }
//    }
//
//    public static PoolConexiones getPoolConexiones(){
//        if(pool == null){
//            System.out.println("POOL - Creando el único Pool");
//            pool = new PoolConexiones();
//        }
//        return pool;
//    }
//
//    
//    public synchronized Connection getConnection() throws SQLException {
//        if (!availableConnections.isEmpty()) {
//            Connection existingConnection =(Connection)availableConnections.lastElement();
//            int lastIndex = availableConnections.size() - 1;
//            availableConnections.removeElementAt(lastIndex);
//            if (existingConnection.isClosed()) {
//                System.out.println("POOL - Conexión disponible, pero cerrada ... crear otra!");
//                notifyAll();
//                return(getConnection());
//            }
//            else {
//                // VERIFICAR SI LA CONEXION ESTÁ INVALIDA
//                try{
//                    Statement stmt = existingConnection.createStatement();
//                    stmt.execute("SELECT (CURRENT TIMESTAMP) FROM SYSIBM.SYSDUMMY1");   
//                } catch (SQLException err){
//                    System.out.println("POOL - Conexión disponible, pero inválida ... crear otra!");
//                    notifyAll();
//                    return(getConnection());
//                }
//                busyConnections.addElement(existingConnection);
//                return(existingConnection);
//            }
//        }
//        else {
//            if ((totalConnections() < maxConnections) &&!connectionPending) {
//                System.out.println("Creando una conexión en BackGround");
//                makeBackgroundConnection();
//            }
//            else
//                if (!waitIfBusy) {
//                    throw new SQLException("Connection limit reached");
//                }
//            try {
//                wait();
//            }
//            catch(InterruptedException e) {
//                System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb->PoolConexiones->getConnection() : "+e.getMessage());
//            }
//            return(getConnection());
//        }
//    }
//    
//    
//    private void makeBackgroundConnection() {
//        connectionPending = true;
//        try {
//            Thread connectThread = new Thread(this);
//            connectThread.start();
//        }
//        catch(OutOfMemoryError e) {
//            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb->PoolConexiones->makeBackgroundConnection() : "+e.getMessage());
//        }
//    }
//    
//    public void run() {
//        try {
//            Connection connection = ProveedorAS.getConnection();
//            synchronized(this) {
//                availableConnections.addElement(connection);
//                connectionPending = false;
//                notifyAll();
//            }
//        }
//        catch(Exception e) {
//            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb->PoolConexiones->run() : "+e.getMessage());
//        }
//    }
//    
//    public synchronized void cierraConexion(Connection connection) {
//        try{
//            System.out.println("LImpia la conexión"+toString());
//            if(busyConnections.removeElement(connection)){
//                connection.close();
//    //            availableConnections.addElement(connection);
//            }
//            System.out.println("Después de Limpiarla"+toString());
//            notifyAll();
//        }
//        catch(Exception e) {
//            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb->PoolConexiones->run() : "+e.getMessage());
//        }
//        
//    }
//    
////    public synchronized void cierraConexion(Connection connection) {
////        System.out.println("LImpia la conexión"+toString());
////        if(busyConnections.removeElement(connection)){
////            availableConnections.addElement(connection);
////        }
////        System.out.println("Después de Limpiarla"+toString());
////        notifyAll();
////    }
//    
//    public synchronized int totalConnections() {
//        return(availableConnections.size() +
//        busyConnections.size());
//    }
//    
//    public synchronized void closeAllConnections() {
//        closeConnections(availableConnections);
//        availableConnections = new Vector();
//        closeConnections(busyConnections);
//        busyConnections = new Vector();
//    }
//    
//    private void closeConnections(Vector connections) {
//        try {
//            for(int i=0; i<connections.size(); i++) {
//                Connection connection =(Connection)connections.elementAt(i);
//                if (!connection.isClosed()) {
//                    connection.close();
//                }
//            }
//        } catch(Exception e) {
//            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb->PoolConexiones->closeConnections() : "+e.getMessage());
//        }
//    }
//
//    public static PoolConexiones getConnectionPoolReLoad(){
//        try{
//            if (pool != null)
//                pool.closeAllConnections();
//
//            pool = new PoolConexiones();
//        }
//        catch (Exception e){
//            e.printStackTrace();
//            try
//                {
//                    pool = new PoolConexiones();
//                }
//                catch(Exception e2)
//                {
//                    System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb ConnectionPool  getConnectionPoolReLoad() : "+e2.toString());
//                }
//                System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesemb  ConnectionPool  getConnectionPoolReLoad() : "+e.getMessage());
//        }
//        return pool;
//    }
//    
//    public synchronized String toString() {
//        String info =  "PoolConexiones(disponibles=" + availableConnections.size() +
//        ", ocupadas=" + busyConnections.size() +
//        ", maximo=" + maxConnections;
//        return(info);
//    }
//}