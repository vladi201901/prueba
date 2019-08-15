/*
 * wlValidaAccesoExternoServlet.java
 *
 * Created on 25 de abril de 2008, 03:14 PM
 */

package Servlets;

import java.io.*;
import java.net.*;

import javax.servlet.*;
import javax.servlet.http.*;

import Beans.*;
import Dispatchers.*;

/**
 *
 * @author Desarrollo
 * @version
 */
public class wlValidaAccesoExternoServlet extends HttpServlet {
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        String key = request.getParameter("key");
        String usuario = request.getParameter("usuario");
        String rq_menu = request.getParameter("menu");
        String rq_opcion = request.getParameter("opcion");
        int rq_iopcion = 1;
        if(rq_opcion!=null) rq_iopcion = Integer.parseInt(rq_opcion);
        boolean isOK = true;
        String  nombre_general_usr="";
        int tipoUsuario=1;
        
        //      validar key ..........................
        System.out.println("PostDesembolsoPrint --> wlValidaAccesoExternoServlet --> key:"+key);
        
        if(isOK)
        {
            wlInicialDispatcher iniDisp = new wlInicialDispatcher();
            wlGeneralBean objusuario = iniDisp.ObtenerDatosInicialesCliente(usuario);
            
            //if(objusuario!=null && objusuario.getCodAgencia()!=0 && objusuario.getCodCear()!=null && objusuario.getCodCear().trim().length()>0 && !objusuario.getCodCear().trim().equals("0"))
//            if(objusuario!=null && objusuario.getCodAgencia()!=0 && objusuario.getCodCear()!=null && objusuario.getCodCear().trim().length()>0 )
            if(objusuario!=null && objusuario.getCodAgencia()!=0 && objusuario.getCodCear()!=null  )
            {
                nombre_general_usr = objusuario.getNomFuncionario();
                tipoUsuario = objusuario.getTipo_usuario();
                iniDisp.RegistraConsulta(usuario, nombre_general_usr, tipoUsuario, rq_menu, rq_iopcion);
                
                iniDisp.ObtenerCadenas(objusuario);
                session.removeAttribute("objUsuario");
                session.setAttribute("objUsuario", objusuario);
                response.sendRedirect("/PostDesembolsoPrint/pages/ListaCadenas.jsp?selectAll=0");
            }
            else
            {
                response.sendRedirect("/PostDesembolsoPrint/pages/LogUsr.jsp?flag=5&usuario="+usuario);
            }
        }
        else
        {
            response.sendRedirect("/PostDesembolsoPrint/pages/LogUsr.jsp?flag=0");
        }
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
