<%
String rutabase=request.getContextPath();
%>
<html>
<head>
<!--estilos de las capas de la barra de desplazamiento en el caso de Internet Explorer-->  
<style>  
#fondobarra{position:absolute;left:0px;top:0px;background-color:#2a2a2a;}
#barra {position:absolute;left:0px;top:0px;background-color:#a4a4a4;}
</style>
<!--fin de los estilos de las capas-->

<script language="JavaScript" type="text/javascript">
function aleatorio(inferior,superior){ 
    numPosibilidades = superior - inferior 
    aleat = Math.random() * numPosibilidades 
    aleat = Math.round(aleat) 
    return parseInt(inferior) + aleat 
} 

/**
* tiempo de recorrido de la barra de progreso (en segundos)
*/
var duracion=aleatorio(12,16);
/**
* accion a ejecutar despues de finalizar la barra de progreso.
* cargamos una nueva pagina.
*/
function accion()
{
window.location="<%=rutabase%>/pages/cierra.jsp";
}
/***
* variables base. NO CAMBIAR
*/
var clipderecho=0; // define el recorte inicial derecho de la barra de progreso
var anchuraIE=0;  // define la anchura inicial de la barra de progreso para Internet Explorer
var anchuraN6=0;  // define la anchura inicial de la barra de progreso para Nestcape Navigator 6x
var anchuraNC=0  // define la anchura inicial de la barra de progreso para Nestcape Navigator 4x
/**
* funcion que inicializa la barra de progreso
*/
function inicializabarra()
{
/**
* para Internet Explorer
*/
if (document.all)
{
/**
* hacemos visible al barra padre
*/
document.all['barrapadre'].style.visibility="visible";
/**
* asignamos a la variable anchura Ie el valor de la anchura de la barra de progreso
*/
anchuraIE=document.all['barra'].style.pixelWidth;
/**
* variable de tiempo que llama a la funcion incrementaIE cada 50  milisegundos
* con lo que la barra de progreso va aumentando hacia la derecha
*/
arrancaIE=setInterval("incrementaIE()",40);
}
else  if(document.getElementById)
{
/**
* hacemos visible al barra padre
*/
document.getElementById('barrapadre').style.visibility="visible";

/**
* asignamos a la variable anchura Ie el valor de la anchura de la barra de progreso
*/
anchuraN6=parseInt(document.getElementById('barra').style.width);
/**
* variable de tiempo que llama a la funcion incrementaN6 cada 50  milisegundos
* con lo que la barra de progreso va aumentando hacia la derecha
*/
arrancaN6=setInterval("incrementaN6()",40);
}
/**
* para Nestcape Navigator 4x
*/
else if (document.layers)
{
/*
* asignamos a la variable anchuraNC el valor de la anchura clipeada del layer fondobarra
* nota como llegamos a este layer mediante su ruta completa padre-hijo
*/
anchuraNC=document.barrapadreNS.document.fondobarraNS.clip.width;
/**
* asignamos un valor de clipeo derecho cero al layer interno barraNC, que es e&ntildel que nos
* crea la barra despazante en Nestcape Navigator 4x
*/               
document.barrapadreNS.document.barraNC.clip.right=0;
/**
* hacemos visible el layer padre de la barra
*/
document.barrapadreNS.visibility="show";
/**
* variable de tiempo que llama a la funcion incrementaNC cada 50  milisegundos, con lo que se va 
* repitiendo el proceso, y la barra de progreso se va desplazando a la derecha
*/
arrancaNC=setInterval("incrementaNC()",40);
 }
}
/**
* funcion para incrementar el ancho de la barra de desplazamiento en Internet Explorer
*/
function incrementaIE()
{
/**
* recortamos la barra dinamicamente
*/
barra.style.clip="rect(0 "+clipderecho+" auto 0)";
/**
* mensaje adicional en la barra de estado del navegador
*/
window.status="Procesando...";
/**
* si el valor del clipeo derecho de la barra de desplazamiento es menor que la variable de anchura
* fijada para este navegador >> continuamos el clipeo derecho un numero de pixels fijados
* por la duracion que queremos que tenga el progreso de la barra
*/
if (clipderecho<anchuraIE)
{
clipderecho=clipderecho+(anchuraIE/(duracion*20));
}
/**
* si no es asi (lo que significa que la barra ha llegado al final de su desplazamiento) >>
*/
else
{
/**
* eliminamos el mensaje de la barra de estado del navegador
*/
window.status="";
/**
* ponemos a cero el contador de tiempo para Internet Explorer
*/
clearInterval(arrancaIE);
/**
* llamamos a la accion definida para cuando acabe la barra de progreso
*/
accion();
 }
}
     
/**
* funcion para incrementar el ancho de la barra de desplazamiento en Nestcape Navigator 6x
*/
function incrementaN6()
{
/**
* recortamos la barra dinamicamente
*/
document.getElementById('barra').style.clip="rect(0 "+clipderecho+" auto 0)";
/**
* mensaje adicional en la barra de estado del navegador
*/
window.status="Procesando...";
/**
* si el valor del clipeo derecho de la barra de desplazamiento es menor que la variable de anchura
* fijada para este navegador >> continuamos el clipeo derecho un numero de pixels fijados
* por la duracion que queremos que tenga el progreso de la barra
*/
if (clipderecho<anchuraN6)
{
clipderecho=clipderecho+(anchuraN6/(duracion*20));
}
/**
* si no es asi (lo que significa que la barra ha llegado al final de su desplazamiento) >>
*/
else
{
/**
* eliminamos el mensaje de la barra de estado del navegador
*/
window.status="";
/**
* ponemos a cero el contador de tiempo para Internet Explorer
*/
clearInterval(arrancaN6);
/**
* llamamos a la accion definida para cuando acabe la barra de progreso
*/
accion();
 }
}
      
/**
* funcion para incrementar el ancho de la barra de desplazamiento en Nestcape Navigator 4x
*/
function incrementaNC()
{
/**
* si el clip derecho del layer hijo de progeso es menor que el numero de pixels que deseemos...
*/
if (clipderecho<202)
{
/**
* sacamos el mensaje adicional en la barra de estado
*/
window.status="Procesando...";
/**
* recortamos el layer hijo de la barra de progreso
*/
document.barrapadreNS.document.barraNC.clip.right=clipderecho;
/**
* aumentamos el valor de la variable de clipeo derecho un numero de pixels determinado
* por la duracion que queramos darle a la barra en Nestcape Navigator 4x
*/
clipderecho=clipderecho+(anchuraNC/(duracion*20));
}
/**
* en el caso de que el clip derecho del layer hijo sea igual o mayor que el deseado...
*/
else
{
/**
* eliminamos el mensaje adicional de la barra de estado del navegador
*/
window.status="";
/**
* ponemos a cero el contador de tiempo definido para Nestcape Navigator 4x
*/
clearInterval(arrancaNC);
/**
* llamamos a la accion predefinida para cuando acabe la barra de progreso
*/
accion();
 }
}     
</script>
    
</head>

<body bgcolor="#e0ffff" onLoad="inicializabarra();return false;">
  <center>
   <!--mensaje informativo. SE PUEDE QUITAR SIN PROBLEMAS-->    
     
    <!--fin del mensaje informativo-->
    <!--escribimos las capas para la barra de desplazamiento en el caso de Internet Explorer-->
    <script language="JavaScript" type="text/javascript">
        if (document.all || document.getElementById)
        {
            document.write('<div id="barrapadre" style="position:relative;width:200px;height:20px;visibility:hidden;">');
            document.write('<div id="fondobarra" style="width:200px;height:20px;z-index:9;color:White;font-weight:bold;font-size:12px;font-family:verdana;text-align:center;padding-top:3px;">Procesando Envio</div>');
            document.write('<div id="barra" style="width:200px;height:20px;z-index:10;color:Black;font-weight:bold;font-size:12px;font-family:verdana;text-align:center;padding-top:3px;">Envio Procesado</div>');
            document.write('</div>');
        }
    </script>
    <!--fin del codigo paea Internet Explorer-->

    <!--layers de la barra de desplazamiento en el caso de Nestcape Navigator 4x-->
    <ilayer name="barrapadreNS" visibility="hide" width="200" height="20" left="280">
      <layer name="fondobarraNS" bgcolor="#2a2a2a" width="200" height="20" z-index="10" left="0 " top="0"></layer>
      <layer name="barraNC" bgcolor="#a4a4a4" width="200" height="20" z-index="11" left="0" top="0">&nbsp;&nbsp;<font face="Verdana,Helvetica" size="2"></font></layer>
    </ilayer>
    <!--fin de los layers de la barra para Nestcape 4x-->
  </center>

</body>
</html>

