/*
 * wlValidarServlet.java
 *
 * Created on 23 de enero de 2008, 10:36 AM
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
public class wlValidarServlet extends HttpServlet {
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        String usuario = request.getParameter("usuario");
        String password = request.getParameter("password");
        usuario = usuario.toUpperCase();
        password = password.toUpperCase();
//        wlGeneralBean objusuario = wlInicialDispatcher.ValidarUsuario(usuario, password );
        wlInicialDispatcher iniDisp = new wlInicialDispatcher();
        wlGeneralBean objusuario = iniDisp.ObtenerDatosInicialesCliente(usuario);
        objusuario.setFlag(1);
        
        System.out.println("PostDesembolsoPrint --> wlValidarServlet ");
        
        if(objusuario.getFlag()==1)
        {
//            if(objusuario!=null && objusuario.getCodAgencia()!=0 && objusuario.getCodCear()!=null && objusuario.getCodCear().trim().length()>0 )
            if(objusuario!=null && objusuario.getCodAgencia()!=0 && objusuario.getCodCear()!=null  )
            {
                iniDisp.ObtenerCadenas(objusuario);
                session.removeAttribute("objUsuario");
                session.setAttribute("objUsuario", objusuario);
                response.sendRedirect("/PostDesembolsoPrint/pages/ListaCadenas.jsp?selectAll=0");
            }
            else
            {
                response.sendRedirect("/PostDesembolsoPrint/pages/LogUsr.jsp?flag=6&usuario="+usuario);
            }
        }        
        else
        {
            if(objusuario.getFlag()==2)     //  cuando el password es igual al usuario
            {
//                session.removeAttribute("Usuario");
//                session.setAttribute("Usuario", usuario);
//                session.removeAttribute("AppID");
//                session.setAttribute("AppID", "1");                 
                response.sendRedirect("/AdministradorClaves/pages/LogNuevaClave.jsp?usuario="+usuario+"&appid=1");
            }
            else        // cuando el password es incorrecto
                response.sendRedirect("/PostDesembolsoPrint/pages/LogUsr.jsp?flag="+objusuario.getFlag()+"&usuario="+usuario);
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
