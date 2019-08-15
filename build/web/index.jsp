<%@page contentType="text/html"%>
<%String rutabase=request.getContextPath();%>
<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.0 Transitional//EN">
<HTML><HEAD>

<TITLE>Impresión Post Desembolso </TITLE>
<LINK REL="SHORTCUT ICON" href="<%=rutabase%>/img/icono1.ico">
<META content="text/html; charset=iso-8859-1" http-equiv=Content-Type>

<script language="JavaScript">

function OpenWin() {
   var w=screen.width;
   var h=screen.height;
   var posTop=(h-200)/2;
   var posLeft=(w-310)/2;
   var position='left='+posLeft+',top='+posTop;
   var newWindow=window.open('/PostDesembolsoPrint/pages/LogUsr.jsp?flag=0','','status=yes,toolbar=no,location=no,directories=no,menubar=no,scrollbars=yes,resizable=yes,copyhistory=no,height=250,width=330,'+position)
}

function MM_swapImgRestore() { //v3.0
  var i,x,a=document.MM_sr; for(i=0;a&&i< a.length&&(x=a[i])&&x.oSrc;i++) x.src=x.oSrc;
}

function MM_preloadImages() { //v3.0
  var d=document; if(d.images){ if(!d.MM_p) d.MM_p=new Array();
    var i,j=d.MM_p.length,a=MM_preloadImages.arguments; for(i=0; i< a.length; i++)
    if (a[i].indexOf("#")!=0){ d.MM_p[j]=new Image; d.MM_p[j++].src=a[i];}}
}

function MM_findObj(n, d) { //v4.0
  var p,i,x;  if(!d) d=document; if((p=n.indexOf("?"))>0&&parent.frames.length) {
    d=parent.frames[n.substring(p+1)].document; n=n.substring(0,p);}
  if(!(x=d[n])&&d.all) x=d.all[n]; for (i=0;!x&&i< d.forms.length;i++) x=d.forms[i][n];
  for(i=0;!x&&d.layers&&i< d.layers.length;i++) x=MM_findObj(n,d.layers[i].document);
  if(!x && document.getElementById) x=document.getElementById(n); return x;
}

function MM_swapImage() { //v3.0
  var i,j=0,x,a=MM_swapImage.arguments; document.MM_sr=new Array; for(i=0;i<(a.length-2);i+=3)
   if ((x=MM_findObj(a[i]))!=null){document.MM_sr[j++]=x; if(!x.oSrc) x.oSrc=x.src; x.src=a[i+2];}
}

</script>
</HEAD>
<body onLoad="MM_preloadImages('./img/loginenter_over.gif')">
<DIV HALIGN="middle">
  <table width="100%" border="0" cellspacing="0" cellpadding="0" height="100%">
    <tr>
      <td>&nbsp;</td>
      <td width="240" align="right">&nbsp;</td>
      <td width="76">&nbsp;</td>
      <td width="364">&nbsp;</td>
      <td>&nbsp;</td>
    </tr>
    <tr>
      <td height="136" colspan="2" rowspan="5" align="center"><IMG src="./img/bcocampo.jpg" align=center width="450" >
</td>
      <td width="440" align="center" height="136" colspan="2"><img src="./img/agrobanco.gif" width="364" height="124" vspace="0" hspace="0"></td>
      <td height="136">&nbsp;</td>
    </tr>
    <tr>
  
      <td align="center" height="69"colspan='3'><font color='#00008B' size='5'><b>Impresión de Documentos de Desembolso</b></font></td>
    
    </tr>
    <tr>
      <td  height="72"><a href="javascript: OpenWin()" onMouseOut="MM_swapImgRestore()" onMouseOver="MM_swapImage('enter','','./img/loginenter_over.gif',1)"><img name="enter" border="0" src="./img/loginenter.gif" width="76" height="72"></a></td>
      <td  height="72"><img src="./img/login55gif.gif" width="364" height="72" vspace="0" hspace="0"></td>
      <td height="72">&nbsp;</td>
    </tr>
    <tr>      
      <td width="76" height="88">&nbsp;</td>
      <td width="364" height="88">&nbsp;</td>
      <td height="88">&nbsp;</td>
    </tr>
    <tr>
      <td width="76" height="39">&nbsp;</td>
      <td width="364" height="39">&nbsp;</td>
      <td height="39">&nbsp;</td>
    </tr>
    <tr>
      <td>&nbsp;</td>
      <td width="240" align="right">&nbsp;</td>
      <td width="76">&nbsp;</td>
      <td width="364">&nbsp;</td>
      <td>&nbsp;</td>
    </tr>
  </table>
</DIV>

</BODY>
</HTML>