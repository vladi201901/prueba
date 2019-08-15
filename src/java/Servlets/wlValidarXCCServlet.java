/*
 * wlValidarXCCServlet.java
 *
 * Created on 31 de marzo de 2008, 12:56 PM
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
public class wlValidarXCCServlet extends HttpServlet {
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        HttpSession session = request.getSession(true);
        String usuario = (String)session.getAttribute("Usuario");
        String password = (String)session.getAttribute("Password");
        session.removeAttribute("Usuario");
        session.removeAttribute("Password");
        usuario = usuario.toUpperCase();
        password = password.toUpperCase();
        wlInicialDispatcher iniDisp = new wlInicialDispatcher();
        wlGeneralBean objusuario = iniDisp.ValidarUsuario(usuario, password );
        if(objusuario.getCodAgencia()!=0)
        {
            iniDisp.ObtenerCadenas(objusuario);
            session.removeAttribute("objUsuario");
            session.setAttribute("objUsuario", objusuario);
            response.sendRedirect("/PostDesembolsoPrint/pages/ListaCadenas.jsp?selectAll=0");
        }
        else
        {
            if(objusuario.getFlag()==2)     //  cuando el password es igual al usuario
            {
                session.removeAttribute("Usuario");
                session.setAttribute("Usuario", objusuario.getUsuario());
                session.removeAttribute("AppID");
                session.setAttribute("AppID", "1");
                response.sendRedirect("/AdministradorClaves/pages/LogNuevaClave.jsp");
            }
            else        // cuando el password es incorrecto
                response.sendRedirect("/PostDesembolsoPrint/pages/LogUsr.jsp?flag="+objusuario.getFlag());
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
