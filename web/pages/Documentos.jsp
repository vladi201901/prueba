<%@page contentType="text/html"%>

<%
String rutabase=request.getContextPath();
%>

<html>
    <head>        
        <title>JSP Page</title>
        <link Href="<%=request.getContextPath()%>/styles/stylex.css" rel="stylesheet">
    </head>
    <body>
        <form name="formDocumento" method="post">
            <table border='1' align=center width='80%' id="tb1" >
                <tr>
                    <td width='100%'  colspan="20" align=center id="trtit" ><b>DOCUMENTACIÓN POST DESEMBOLSO</b></td>
                </tr> 
                <tr>
                    <td colspan='20' width='100%' id="tb2">
                        <table width='100%'  align=center>                                                                                                  
                            <tr><td width='100%' colspan='20' align=right>&nbsp;</td></tr>
                            <tr>
                                <td width="85%" colspan="17" >&nbsp;</td>
                                <td width="5%"  ><a href="<%=request.getContextPath()%>/wlRevalidaCadenasServlet"><img src="<%=request.getContextPath()%>/img/atras.gif" height="15" width="53"  alt="Atrás" border="0"></a></td>
                                <td width="5%" align="center">
                                    <a href="#J">
                                        <image name="salir" src="<%=request.getContextPath()%>/img/salir.gif" height="25" width="27"  alt="Salir" border="0" onclick="javascript:window.close()">
                                    </a>                            
                                </td>
                                <td width='5%' >&nbsp;</td>
                            </tr>
                        </table>
                    </td>
                </tr>                                                                                                                    
                <tr>
                    <td width="100%"  rowspan="15">
                        <iframe name='objpropuesta' src="<%=rutabase%>/wlGeneraPrintServlet" frameborder="1" id='obj_mappa_del_gruppo' width="100%" height="500"  scrolling="auto"> 
                        </iframe>
                    </td>
                </tr>
            </table>
        </form>
    </body>
</html>
