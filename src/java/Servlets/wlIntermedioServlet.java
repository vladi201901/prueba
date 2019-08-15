/*
 * wlIntermedioServlet.java
 *
 * Created on 30 de enero de 2008, 06:18 PM
 */

package Servlets;

import java.io.*;
import java.net.*;

import javax.servlet.*;
import javax.servlet.http.*;

import Beans.*;
import Controllers.*;
import Dispatchers.*;

/**
 *
 * @author Desarrollo
 * @version
 */
public class wlIntermedioServlet extends HttpServlet {
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
        HttpSession session = request.getSession(true);
        wlGeneralBean objUsuario = (wlGeneralBean)session.getAttribute("objUsuario");
        wlCadenaArrayBean cadenas = objUsuario.getCadenas();
        wlCadenaArrayBean cadenasXPrint = new wlCadenaArrayBean();
        wlCadenaBean cadenaXPrint = null;
        int tamanho =  cadenas.size(), indice=0, codCadena=0, numDesembolso=0;
        String cadena = "";
        for(int i =0; i<tamanho; i++)
        {
            cadena = request.getParameter("cadena"+i);            
            if(cadena!=null)
            {
                cadena = cadena.trim();
                indice = cadena.indexOf("_");
                codCadena = Integer.parseInt(cadena.substring(0,indice));
                indice++;
                numDesembolso = Integer.parseInt(cadena.substring(indice));
                cadenaXPrint = new wlCadenaBean();
                cadenaXPrint.setCodigo(codCadena);
                cadenaXPrint.setNumDesembolso(numDesembolso);
                cadenasXPrint.add(cadenaXPrint);
            }
        }
        
        wlParametrosBean parametros = new wlParametrosBean();
//        String cadena = request.getParameter("cadena");        
//        int i_cadena = Integer.parseInt(cadena);
        
//        String ndesembolso = request.getParameter("ndesembolso");
//        int i_desembolso = Integer.parseInt(ndesembolso);
        parametros.setCadenas(cadenasXPrint);
        String orden = request.getParameter("orden");
        String liquidacion = request.getParameter("liquidacion");
        String cronograma = request.getParameter("cronograma");
        String anexo = request.getParameter("anexo");
//        parametros.setCodCadena(i_cadena);
//        parametros.setNumDesembolso(i_desembolso);
        parametros.setOrden(orden);
        parametros.setLiquidacion(liquidacion);
        parametros.setAnexo(anexo);
        parametros.setCronograma(cronograma);
        
        session.removeAttribute("parametros");
        session.setAttribute("parametros", parametros);
        response.sendRedirect("/PostDesembolsoPrint/pages/Documentos.jsp"); 
    }
    
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /** Handles the HTTP <code>GET</code> method.
     * @param request servlet request
     * @param response servlet response
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /** Handles the HTTP <code>POST</code> method.
     * @param request servlet request
     * @param response servlet response
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        processRequest(request, response);
    }
    
    /** Returns a short description of the servlet.
     */
    public String getServletInfo() {
        return "Short description";
    }
    // </editor-fold>
}
