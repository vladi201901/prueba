<%@page contentType="text/html"%>
<%
    String usuario = request.getParameter("usuario");
    if(usuario==null)
        usuario="";
    if(usuario.length()>0)
        usuario.trim();
        
    String sflag= request.getParameter("flag");
    int flag=0;
    if(sflag!=null && sflag.length()>0)
    {
        flag = Integer.parseInt(sflag);
    }
        %>
<html>
<head><title>Validación</title>

<SCRIPT LANGUAGE="JavaScript">
   
   function validar(){
    if(document.forms[0].usuario.value==""){
        alert("Ingrese Usuario");
        document.forms[0].usuario.focus();
    }
    else 
    {    
        if(document.forms[0].password.value=="")
        {
            alert("Ingrese Password");
            document.forms[0].password.focus();
        }
        else
        {
            document.forms[0].submit();
        }
    }
   }
   var tecla;
    function capturaTecla(e) 
    { 
        if(document.all)
            tecla=event.keyCode;
        else
        {
            tecla=e.which; 
        }
        if(tecla==13)
        {
            if(document.forms[0].usuario.value==""){
                alert("Ingrese Usuario");
                document.forms[0].usuario.focus();
            }
            else  
            {
                if(document.forms[0].password.value=="")
                {
                    alert("Ingrese Password");
                    document.forms[0].password.focus();
                }
                else
                {
                    document.forms[0].submit();
                }
            } 
        }
    }  
 document.onkeydown = capturaTecla;
</SCRIPT>
<SCRIPT LANGUAGE="JavaScript">
  var newWin
  var isIE3 = (navigator.appVersion.indexOf("MSIE 3") != -1) ? true : false
  function setLayout() {
		self.resizeTo(310,220);
	var w=screen.width;
	var h=screen.height;
	var posTop=(h-200)/2;
	var posLeft=(w-310)/2;
	self.moveTo(posLeft,posTop);  
                    }
</SCRIPT>
</head>
<body bgcolor="#e0ffff" onLoad="setLayout()"  leftMargin="0" topMargin="0" marginheight="0" marginwidth="0" scroll="no" >
<CENTER>
    <table align="center">
    <form name="form12" method="post" action="<%=request.getContextPath()%>/wlValidarServlet">
        <br>
    <tr align=center>
        <td>
            <table WIDTH="100%" align=center  class="tbenter" BORDER=0>
                <tr>
                <td width='40%' align=left>
                <b><font color='#00008B'>&nbsp;&nbsp;Usuario</font></b>
                </td>
                <td  width='60%' align=left>
                <INPUT TYPE="text" SIZE=15 MAXLENGTH=12 NAME="usuario" VALUE="<%=usuario%>">
                </td>
                </tr>
                <tr>
                <td width='40%' align=left>
                <b><font color='#00008B'>&nbsp;&nbsp;Password</font></b>
                </td>
                <td  width='60%' align=left>
                <INPUT TYPE="password" SIZE=15 MAXLENGTH=12 NAME="password">
                </td>
                </tr>
                <tr>
                <TD align="center"  colspan="2" >
                <a href="#"><img name="imgLogin" src="../img/login.gif" onClick="validar();" border="0"></a>
                </TD>
                </tr>	
            </table>
        </td>
    </tr>
    <!--<br>
    <tr align="center">
    <TD align="center"  colspan="2" WIDTH="100%">
    <a href="#" ><img name="imgLogin" src="../img/login.gif" onClick="validar();" border="0"></a>
    </TD>
    </tr>	-->
    </form>
    </table>
</CENTER>
<%-- <jsp:useBean id="beanInstanceName" scope="session" class="beanPackage.BeanClassName" /> --%>
<%-- <jsp:getProperty name="beanInstanceName"  property="propertyName" /> --%>
<script language="JavaScript">
  document.forms[0].usuario.focus();
  document.forms[0].usuario.select();
</script>
<%
    
    
    if(flag==4)
    {
        %>
        <script language="JavaScript">
            alert('Usuario Incorrecto');
            document.forms[0].usuario.focus();
            document.forms[0].usuario.select();
        </script>
        <%
    }
    else
    {
        if(flag==3)
        {
            %>
            <script language="JavaScript">
                alert('Password Incorrecto');
                document.forms[0].password.focus();
                document.forms[0].password.select();
            </script>
<%   }
        else
        {
             if(flag==5)
            {
                %>
                <script language="JavaScript">
                    alert('No se ha encontrado informacion asociada al usuario Ingresado');
                    document.forms[0].usuario.focus();
                    document.forms[0].usuario.select();
                </script>
    <%   }
             else
             {
                 if(flag==6)
                 {
                      %>
                    <script language="JavaScript">
                        alert('Usuario no pertenece a un CEAR');
                        document.forms[0].usuario.focus();
                        document.forms[0].usuario.select();
                    </script>
        <%
                 }
                 else
                 {
                     if(usuario!=null && usuario.length()>0)
                    {
                         %>
                        <script language="JavaScript">
                            alert('Ingrese su Nueva Clave.');
                        </script>
                        <%
                    }
                 }                 
             }
        }
    }
    %>
</body>
</html> 
