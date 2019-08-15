/*
 * wlRevalidaCadenasServlet.java
 *
 * Created on 25 de marzo de 2008, 05:31 PM
 */

package Servlets;

import Beans.wlGeneralBean;
import Dispatchers.wlInicialDispatcher;
import java.io.*;
import java.net.*;

import javax.servlet.*;
import javax.servlet.http.*;

/**
 *
 * @author Desarrollo
 * @version
 */
public class wlRevalidaCadenasServlet extends HttpServlet {
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
       HttpSession session = request.getSession(true);
       wlGeneralBean objUsuario = (wlGeneralBean)session.getAttribute("objUsuario");
       new wlInicialDispatcher().ObtenerCadenas(objUsuario);
       session.removeAttribute("objUsuario");
       session.setAttribute("objUsuario", objUsuario);
       response.sendRedirect("/PostDesembolsoPrint/pages/ListaCadenas.jsp?selectAll=0"); 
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
