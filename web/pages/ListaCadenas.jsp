<%@page contentType="text/html"%>

<%@ page import = "Controllers.*"%>
<%@ page import = "Beans.*"%>
<%String selectAll= request.getParameter("selectAll");
    int i_selectAll=0;
    if(selectAll!=null && selectAll.length()>0)
    {
        i_selectAll = Integer.parseInt(selectAll);
    }
        %>
<%  
    String rutabase=request.getContextPath();
    wlGeneralBean objUsuario = (wlGeneralBean)session.getAttribute("objUsuario");
    wlCadenaArrayBean cadenas = objUsuario.getCadenas();
%>
<html>
<head><title>JSP Page</title>
<script language="JavaScript">
function procesa_cierre(pAccion) {
                
                if (pAccion=="SALIR")
                {
                    document.all("accion").value=pAccion;
                    document.formCadenas.submit();                                                                    
                }
            }
            
function  ObtenerCodCadena(codcadena)
{
    if(document.forms[0].ndesembolso.value==''||document.forms[0].ndesembolso.value==' '||document.forms[0].ndesembolso.value=='  '||document.forms[0].ndesembolso.value=='   '||document.forms[0].ndesembolso.value=='    ')
    {
        alert("Ingrese Numero de Desembolso!!!");
        return false;    
    }
    document.forms[0].cadena.value=codcadena;
    document.forms[0].submit(); 
}

function GenerarDocumentos()
{
    if(document.forms[0].orden.checked||document.forms[0].liquidacion.checked||document.forms[0].cronograma.checked||document.forms[0].anexo.checked)
        document.forms[0].submit(); 
    else
    {
        alert("Debe elegir el documento a generar!!!");
        return false;    
    }
}

function barraProgreso(idProceso) {      
       window.open('<%=rutabase%>/pages/carga.jsp?idProceso='+idProceso, 'BarraProgreso', 'width=300, height=70, left=400,     top=200, resizable=no, scrollbars=no'); 
           }
           
</script>
<script language="JavaScript">
var nav4 = window.Event ? true : false;
function acceptNum(evt){ 
// NOTE: Backspace = 8, Enter = 13, '0' = 48, '9' = 57 
var key = nav4 ? evt.which : evt.keyCode; 
return (key <= 13 || (key >= 48 && key <= 57));
}
</script> 
<link Href="<%=request.getContextPath()%>/styles/stylex.css" rel="stylesheet">
</head>
<body onload="javascript:moveTo(0,0);resizeTo(screen.width,screen.height);window.focus()">

<form name="formCadenas" action="<%=request.getContextPath()%>/wlIntermedioServlet" >
    <table border='1' align=center width='800' id="tb1" >
        <input type="hidden" name="cadena" >
        <tr>
            <td width='100%'  colspan="20" align=center id="trtit" ><b>DOCUMENTACIÓN POST DESEMBOLSO</b></td>
        </tr> 
        
        <tr>
            <td colspan='20' width='100%' id="tb2">
                <table width='100%'  align=center>                                                                                                  
                    <tr><td width='100%' colspan='20' align=right>&nbsp;</td></tr>
                    <tr><td width='100%' colspan='20' align=center><font color='#00008B'><b>RELACIÓN DE CADENAS</b></font></td></tr>
                    <tr>
                        <td width="90%" colspan="18" >&nbsp;</td>
                        <td width="5%" align="center">
                            <a href="#J">
                                <image name="salir"  src="<%=request.getContextPath()%>/img/salir.gif" height="25" width="27"  alt="Salir" border="0" onclick="javascript:window.close()">
                            </a>                            
                        </td>
                        <td width='5%' >&nbsp;</td>
                    </tr>
                    <%
                    String dscCear = "";
                    if(objUsuario.getNomCear()!=null)
                        dscCear = "-  "+objUsuario.getNomCear();
                    out.println("<tr><td colspan='20' width='100%' ><table border='1' cellspacing='0' width='100%'><tr bgcolor='#82CD50'>" +
                        "<td colspan='7' width='35%' align=right  ><b>Agencia: "+objUsuario.getNomAgencia()+"</b>&nbsp;&nbsp;&nbsp;&nbsp;</td>" +
                        "<td colspan='13' width='65%' align=left >&nbsp;&nbsp;&nbsp;&nbsp;<b>Analista: "+objUsuario.getNomFuncionario()+"&nbsp;&nbsp;"+dscCear+"</b></td></tr>" +
                        "<tr bgcolor='#82CD50'><td colspan='20' width='100%' align=center ><b>" +
                        "Orden de Pago :&nbsp;<INPUT type='checkbox' name='orden' value='ok'>&nbsp;&nbsp;&nbsp;" +
                        //"Liquidación :&nbsp;<INPUT type='checkbox' name='liquidacion' value='ok'>&nbsp;&nbsp;&nbsp;" +
                        "Cronograma :&nbsp;<INPUT type='checkbox' name='cronograma' value='ok'>&nbsp;&nbsp;&nbsp;" +
                        "Anexo :&nbsp;<INPUT type='checkbox' name='anexo' value='ok'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +
                        "<a href='#J' onclick='barraProgreso(7);GenerarDocumentos()'><img src='"+request.getContextPath()+"/img/play2.jpg' title='Generar Documentos' vspace='0' hspace='0' border='0' height='20'></a></b></td></tr>"+
                        "</table></td></tr>");
                    %>
                    <tr><td colspan="20" width="100%"><hr size="2"  align="center" ></td></tr>
                    <%
                    out.println("<tr><td colspan='20' width='100%' align=center>" +
                        "<table border='1' cellspacing='0' width='100%'><tr bgcolor='#82CD50'>" +
                        "<td colspan='4' width='20%' align=center><a href='ListaCadenas.jsp?selectAll=1'><image name='seleccionar' src='"+request.getContextPath()+"/img/check-blue.gif' alt='Seleccionar Todos' border='0'>&nbsp;&nbsp;&nbsp;</a><b>CÓDIGO</b></td>" +
                        "<td colspan='10' width='50%' align=center><b>NOMBRE</b></td>" +                        
                        "<td colspan='3' width='15%' align=center><b># INTEGRANTES</b></td>" +     
                        "<td colspan='3' width='15%' align=center><b># DESEMBOLSO</b></td></tr></table></td></tr>");
                        
                        int ind=0;
                        wlCadenaBean cadena = null;

                        if(cadenas.size()>0)
                        {
                            for(int i=0; i<cadenas.size(); i++)
                            {
                                ind++; 
                                cadena = new wlCadenaBean();
                                cadena = cadenas.getwlCadenaBean(i);
                                String color=((ind%2==0)?"FAFAD2":"F0FFFF");

                        //        out.println("<tr bgcolor="+color+"><td colspan='4' width='20%' align=RIGHT ><a href='#J' onclick='barraProgreso(7);ObtenerCodCadena("+cadena.getCodigo()+")'><b>"+cadena.getCodigo()+"</b></a>&nbsp;&nbsp;&nbsp;</td>");
                        //        out.println("<td colspan='13' width='65%' align=LEFT>&nbsp;&nbsp;&nbsp;&nbsp;<b>"+cadena.getDescrip()+"</b></td>" +
                       //         "<td colspan='3' width='15%' align=LEFT>&nbsp;&nbsp;&nbsp;&nbsp;<b>"+cadena.getNumDesembolso()+"</b></td></TR>");
                                if(i_selectAll==0)
                                    out.println("<tr bgcolor="+color+"><td colspan='4' width='20%' align=CENTER >" +
                                    "<INPUT type='checkbox' name='cadena"+i+"' value='"+cadena.getCodigo()+"_"+cadena.getNumDesembolso()+"'>" +
                                    "<b>"+cadena.getCodigo()+"</b>&nbsp;&nbsp;&nbsp;</td>");
                                else
                                    out.println("<tr bgcolor="+color+"><td colspan='4' width='20%' align=CENTER >" +
                                    "<INPUT type='checkbox' name='cadena"+i+"' value='"+cadena.getCodigo()+"_"+cadena.getNumDesembolso()+"' checked>" +
                                    "<b>"+cadena.getCodigo()+"</b>&nbsp;&nbsp;&nbsp;</td>");
                                out.println("<td colspan='10' width='50%' align=LEFT>&nbsp;&nbsp;&nbsp;&nbsp;"+cadena.getDescrip()+"</td>" +
                                "<td colspan='3' width='15%' align=RIGHT>"+cadena.getNumIntegrantes()+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>" +
                                "<td colspan='3' width='15%' align=RIGHT>"+cadena.getNumDesembolso()+"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td></TR>");
                            }
                        }
                        else
                        {
                            out.println("<tr><td colspan='20' width='100%' align=CENTER ><b>No se ha encontrado nuevos desembolsos.</b> </td></tr>");
                        }
                    %>
                </table>
            </td>
        </tr>
    </table>
    
    
</form>
</body>
</html>
