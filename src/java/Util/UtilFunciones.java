/*
 * UtilFunciones.java
 *
 * Created on 15 de febrero de 2011, 11:02 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 *
 * @author Desarrollo
 */
public class UtilFunciones {
    
    private static ResourceBundle pro = null;

    /** Creates a new instance of UtilFunciones */
    public UtilFunciones() {
    }
    
    private static void inicializaParametro()
    {
        try {
            pro = ResourceBundle.getBundle("Config"); //Usamos el que ya existia
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    
    public static String getParametro(String clave)
    {
        if (pro==null)
        {
            System.out.println("Llena una sola vez");
            inicializaParametro();
        }
        return pro.getString(clave);
    }

    //YM A - METODO
    public static String FechaActual()
    {
        Calendar c = new GregorianCalendar();  
        int dia = c.get(Calendar.DATE);
        int mes = c.get(Calendar.MONTH)+1;
        String s_mes ="", s_dia="";
        if(dia<10)        
            s_dia = "0"+dia;
        else
            s_dia = dia+"";
        
        if(mes<10)        
            s_mes = "0"+mes;
        else
            s_mes = mes+"";

        String fechaactual =s_dia+"-"+s_mes+"-"+c.get(Calendar.YEAR);
        return fechaactual;
    }

    //YM A - METODO
    public static String HoraActual()
    {
        Calendar c = new GregorianCalendar();  
        int hora = c.get(Calendar.HOUR_OF_DAY);
        int minuto = c.get(Calendar.MINUTE);
        int segundo = c.get(Calendar.SECOND);
        String s_hora="", s_minuto="", s_segundo="";
        if(hora<10)        
            s_hora = "0"+hora;
        else
            s_hora = hora+"";
        
        if(minuto<10)        
            s_minuto = "0"+minuto;
        else
            s_minuto = minuto+"";
        
        if(segundo<10)        
            s_segundo = "0"+segundo;
        else
            s_segundo = segundo+"";
        
        String Horaactual =s_hora+":"+s_minuto+":"+s_segundo;
        return Horaactual;
    }
    
}
