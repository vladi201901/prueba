/*
 * wlInicialDispatcher.java
 *
 * Created on 23 de enero de 2008, 11:00 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Dispatchers;

/**
 *
 * @author wlinares
 */

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
//import java.sql.Statement;

//import java.util.Calendar;
//import java.util.GregorianCalendar;

import java.util.Locale;
import java.text.NumberFormat;
import java.text.DecimalFormat;
import java.sql.Types;

import Conexiones.*;
import Controllers.*;
import Beans.*;

//import Conexion.PoolConexiones_SQL;
import Util.UtilFunciones;

public class wlInicialDispatcher {
    private ResultSet rs=null;
    private Connection conn=null;

    /** Creates a new instance of wlInicialDispatcher */
    private PoolConexiones pool = null;
    private PoolConexiones_SQL pool_SQL = null;
    
    public wlInicialDispatcher() {}
    
    public wlGeneralBean ObtenerDatosInicialesCliente(String usuario) {
        usuario = usuario.toUpperCase();
        wlGeneralBean usr = new wlGeneralBean();
        try {

            pool=PoolConexiones.getPoolConexiones();
            conn = pool.getConnection();
            CallableStatement proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENER_DATOS_INICIALES_CLIENTE(?) }");
            proc.setString(1, usuario.trim());
            rs = (ResultSet) proc.executeQuery();
            
            if(rs.next()) {
                usr.setUsuario(usuario);
                usr.setCodAgencia(rs.getInt(1));
                usr.setNomAgencia(rs.getString(2)!=null?rs.getString(2).trim():"");
                usr.setCodFuncionario(rs.getString(3)!=null?rs.getString(3).trim():"");
                usr.setNomFuncionario(rs.getString(4)!=null?rs.getString(4).trim():"--");
                usr.setCodCear(rs.getString(5)!=null?rs.getString(5).trim():"");
                usr.setNomCear(rs.getString(6)!=null?rs.getString(6).trim():"");
                usr.setTipo_usuario(rs.getInt(7));
                // Modificado x WLH, identificar si agencia tiene o no ventanilla, 23/11/2013
                usr.setTieneCajero(rs.getString(8)!=null?rs.getString(8):"");
                usr.setCodPerfil(rs.getInt(9));      //Actualización para dejar de consultar SQL(lista Operativos) 21/06/2022
            } else {
                usr.setUsuario(usuario);
                usr.setCodAgencia(0);
                usr.setNomAgencia("");
                usr.setCodFuncionario("");
                usr.setNomFuncionario("");
                usr.setCodCear("");
                usr.setNomCear("");
                usr.setTipo_usuario(0);
                usr.setTieneCajero("");
            }
            if(rs!=null){rs.close();}
            if(conn!=null){pool.cierraConexion(conn);}
            
            // Modificado x WLH, cambiar el nombre de la agencia, dependiendo si es oficina o agencia, 23/11/2013
            if(usr.getNomAgencia().trim().length()>0)
            {
                int auxx= usr.getNomAgencia().indexOf("O.E", 0);
                if(usr.getNomAgencia().indexOf("O.E", 0)>=0)
                    usr.setNomAgencia(usr.getNomAgencia().replaceAll("O.E.", "Oficina "));
                else
                    usr.setNomAgencia(("Agencia ").concat(usr.getNomAgencia().trim()));            
            }                                
            
        } catch(Exception e) {
            try {
                if(rs!=null){rs.close();}
                if(conn!=null){pool.cierraConexion(conn);}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ObtenerDatosInicialesCliente() : "+e2.getMessage()+", "+e2.getCause()+", "+e2.getLocalizedMessage()+", "+e2.getStackTrace()+", "+e2.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ObtenerDatosInicialesCliente(): "+e.toString());
        }
        return usr;
    }
    
    public wlGeneralBean ValidarUsuario(String usuario, String password) {
        usuario = usuario.toUpperCase();
        password = password.toUpperCase();
        wlGeneralBean usr = new wlGeneralBean();
        String claveBD="";
        int flag=0;
        try {

            pool=PoolConexiones.getPoolConexiones();
            conn = pool.getConnection();
            CallableStatement proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_VALIDARUSUARIO_SELECT1(?) }");
            proc.setString(1, usuario.trim());
            rs = (ResultSet) proc.executeQuery();
            
            if(rs.next()) {     //  si el usuario existe en la bd
                claveBD = rs.getString(1).trim();
                if(claveBD.equalsIgnoreCase(password)) {
                    if(!usuario.equals(claveBD))    //  si el usuario es diferente a la clave
                    {
                        flag=1;
                    } else    //  si el usuario es igual a la clave
                    {
                        flag=2;
                    }
                } else        //  el password ingresado es incorrecto
                {
                    flag=3;
                }
            } else        //  si el usuario ingresado es incorrecto
            {
                flag=4;
            }
            
            if(flag==1) {

                proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_VALIDARUSUARIO_SELECT2(?,?) }");
                proc.setString(1, usuario.trim());
                proc.setString(2, password.trim());
                rs = (ResultSet) proc.executeQuery();
                
                if(rs.next()) {
                    usr.setUsuario(usuario);
                    usr.setCodAgencia(rs.getInt(1));
                    usr.setNomAgencia(rs.getString(2));
                    usr.setCodFuncionario(rs.getString(3));
                    usr.setNomFuncionario(rs.getString(4));
                    usr.setCodCear(rs.getString(5));
                    usr.setNomCear(rs.getString(6));
                    usr.setFlag(flag);
                } else {
                    usr.setUsuario(usuario);
                    usr.setCodAgencia(0);
                    usr.setNomAgencia("");
                    usr.setCodFuncionario("");
                    usr.setNomFuncionario("");
                    usr.setCodCear("");
                    usr.setNomCear("");
                    usr.setFlag(5);     //   apesar de que el usuario y el password son correctos no se esta encontrando informacion
                }
            } else {
                usr.setUsuario(usuario);
                usr.setCodAgencia(0);
                usr.setNomAgencia("");
                usr.setCodFuncionario("");
                usr.setNomFuncionario("");
                usr.setCodCear("");
                usr.setNomCear("");
                usr.setFlag(flag);
            }
            if(rs!=null){rs.close();}
            if(conn!=null){pool.cierraConexion(conn);}
//            rs.close();
//            pool.cierraConexion(conn);
        } catch(Exception e) {
            try {
                if(rs!=null){rs.close();}
                if(conn!=null){pool.cierraConexion(conn);}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ValidarUsuario() : "+e2.getMessage()+", "+e2.getCause()+", "+e2.getLocalizedMessage()+", "+e2.getStackTrace()+", "+e2.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ValidarUsuario(): "+e.toString());
        }
        return usr;
    }
    
    public void ObtenerCadenas(wlGeneralBean objUsuario) {
        boolean esOperativo=false;
        int codAgencia = objUsuario.getCodAgencia();
        String codFuncionario = objUsuario.getCodFuncionario().trim();
        String codCear = objUsuario.getCodCear();
        int codPerfil = objUsuario.getCodPerfil();
        int i_codCear =0;
        if(codCear!=null && codCear.trim().length()> 0 && !codCear.trim().equals("0")) {
            i_codCear = Integer.parseInt(codCear);
        }
        
        try {
            pool=PoolConexiones.getPoolConexiones();
            conn = pool.getConnection();
            CallableStatement proc = null;
            
            if(i_codCear!=0)    //  El usuario es un analista de cear --> cadenas x cear
            {
                proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERCADENAS_SELECT1(?,?) }");
                proc.setInt(1, codAgencia);
                proc.setInt(2, i_codCear);
            } else {
//                esOperativo = Es_Asistente_Operativo(objUsuario.getUsuario());                
//                if(esOperativo)     //  es un asistente operativo de agencia regional     //Reemplazado por validación de Id de Perfil
                if(codPerfil==2003)   //  es analista de operaciones
                {
                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERCADENAS_SELECT2(?) }");
                    proc.setInt(1, codAgencia);
                } else                //  es un analista de agencia regional
                {
                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERCADENAS_SELECT3(?,?) }");
                    proc.setInt(1, codAgencia);
                    proc.setString(2, codFuncionario);
                }
            }
            
            rs = (ResultSet) proc.executeQuery();
            
            wlCadenaArrayBean cadenas= new wlCadenaArrayBean();
            wlCadenaBean cadena=null;
            while(rs.next()) {
                cadena = new wlCadenaBean();
                cadena.setCodigo(rs.getInt(1));
                cadena.setDescrip(rs.getString(2));
                cadena.setNumDesembolso(rs.getInt(3));
                
                cadena.setNumIntegrantes(rs.getInt(4));
                cadenas.add(cadena);
            }
            objUsuario.setCadenas(cadenas);
            if(rs!=null){rs.close();}
            if(conn!=null){pool.cierraConexion(conn);}
//            rs.close();
//            pool.cierraConexion(conn);
        } catch(Exception e) {
            e.printStackTrace();
            try {
                if(rs!=null){rs.close();}
                if(conn!=null){pool.cierraConexion(conn);}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ObtenerCadenas() : "+e2.getMessage()+", "+e2.getCause()+", "+e2.getLocalizedMessage()+", "+e2.getStackTrace()+", "+e2.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ObtenerCadenas(): "+e.toString());
        }
    }
    
    public boolean Es_Asistente_Operativo(String usuario) {
        boolean esOperativo=false;
        int agencia=0;
        Statement stmt_esOperativo = null;
        Connection conn2 = null;
        try {
            conn2 = ProveedorSQL2.getConnection();
            stmt_esOperativo = conn2.createStatement();
            String sql_esOperativo="SELECT agencia FROM APWOperativos WHERE usuario='"+usuario.trim()+"' and estado=1";
            rs = stmt_esOperativo.executeQuery(sql_esOperativo);
            if(rs.next()) {
                esOperativo = true;
                agencia = rs.getInt(1);
            }
            if(rs!=null){ rs.close();}
            if(stmt_esOperativo!=null){ stmt_esOperativo.close();}
            if(conn2!=null){ conn2.close();}
        } catch(Exception e) {
            try {
                if(rs!=null){ rs.close();}
                if(stmt_esOperativo!=null){ stmt_esOperativo.close();}
                if(conn2!=null){ conn2.close();}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->Es_Asistente_Operativo() : "+e.getMessage()+", "+e.getCause()+", "+e.getLocalizedMessage()+", "+e.getStackTrace()+", "+e.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->Es_Asistente_Operativo() : "+e.getMessage());
        }
        return esOperativo;
    }
    
    public wlIntegranteArrayBean ObtenerDatosXCliente(int codCadena, int numDesembolso, String usuario) {
        wlIntegranteArrayBean integrantes= new wlIntegranteArrayBean();
        wlDetalleDesembolsoArrayBean detalleDesembolsoVector;
        wlDetalleDesembolsoBean detalleDesembolsoBean;
        wlCuotasArrayBean cuotas;
        wlCuotasBean cuota;
        wlDesembolsosArrayBean desembolsos;
        wlDesembolsosBean desembolso;
        wlGarantiasArrayBean garantias;
        wlGarantiasBean garantia;
        String nombConyuge1="", nombConyuge2="", apeConyuge1="",apeConyuge2="", tipoDocConyuge="", numDocConyuge="", ubigeoCliente="", nombPredio="";
        String direcPredio="", referPredio="", ubigeoPredio="", unidProduccion="", cntProduccion="", nombCadena1="", nombCadena2="", nombOperador="", tipoDocOperador="", numDocOperador="" , nomAbogado="";
        String refCliente1="", refCliente2="", comisionDesemb="";
        String clienteDepartamento="", clienteProvincia="", clienteDistrito="";
//        int codActividadEconomica=0;
        String codActividadEconomica="", nombActividadEconomica="";
        float montoPrestamo=0, netoRecibidoCalculado=0;
        
        try {
            //MA: REEMPLAZAR CON LIBSTRP.SP_PD_OBTENERDATOSXCLIENTE_SELECT1

            pool=PoolConexiones.getPoolConexiones();
            conn = pool.getConnection();
            CallableStatement proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT1(?,?) }");/*MOD:MPALACIN 23/08/2013*/
            proc.setInt(1,numDesembolso);
            proc.setInt(2,codCadena);
            rs = (ResultSet) proc.executeQuery();
            
            System.out.println("----> ABC numDesembolso="+numDesembolso+"...codCadena="+codCadena+"...");
            
            String fechaDeCobro = "", fechaDeVencimiento = "", moneda="", nombre="";
            wlIntegranteBean integrante=null;
            
            Locale locale = Locale.US;
            NumberFormat nf = NumberFormat.getNumberInstance(locale);
            String patron="###,###.00";
            DecimalFormat formateador=(DecimalFormat)nf;
            formateador.applyPattern(patron);
            
            while(rs.next()) {
                montoPrestamo=0;
                netoRecibidoCalculado=0;
                integrante = new wlIntegranteBean();
                integrante.setNumPrestamo(rs.getString(1));
                integrante.setTipoDocumento(rs.getString(2));
                integrante.setNumDocumento(rs.getString(3));
                nombre = rs.getString(4).replace('#','Ñ');
                integrante.setNombCliente(nombre);
                /*<INI:R0001>: MPALACIN 23/08/2013 */
                integrante.setNom2Cliente(rs.getString(34).replace('#','Ñ'));
                integrante.setApePatCliente(rs.getString(35).replace('#','Ñ'));
                integrante.setApeMatCliente(rs.getString(36).replace('#','Ñ'));
                /*<FIN:R0001> */
                integrante.setMonto(rs.getFloat(5));
                integrante.setS_monto(rs.getString(5));
                integrante.setS_montoFormateado(formateador.format((double)(rs.getFloat(5))));
                integrante.setIAnhoDesembolso(rs.getInt(6));
                fechaDeCobro = FormateaFecha(rs.getInt(8), rs.getInt(7), rs.getInt(6));
                integrante.setFechaDeCobro(fechaDeCobro);
                integrante.setNumBanco(rs.getString(9));
                integrante.setNumOrdenPago(rs.getString(10));
                //integrante.setClave(rs.getInt(11));
                integrante.setSClave(rs.getString(11));
                moneda = rs.getString(12);
                integrante.setTipoMoneda(moneda.trim());
                if(moneda.trim().equalsIgnoreCase("PEN")) {
                    integrante.setMoneda("S/");
                    integrante.setNomMoneda("SOLES");
                } else
                    if(moneda.trim().equalsIgnoreCase("USD")) {
                    integrante.setMoneda("$");
                    integrante.setNomMoneda("DOLARES");
                    }
                integrante.setMontoDesembolso(rs.getFloat(13));
                integrante.setS_montoDesembolsoFormateado(formateador.format((double)(rs.getFloat(13))));
                integrante.setDirecCliente(rs.getString(14));
                fechaDeVencimiento = FormateaFecha(rs.getInt(15), rs.getInt(16), rs.getInt(17));
                integrante.setFechaVencimiento(fechaDeVencimiento);
//                integrante.setCapitalAdeudado(formateador.format((double)(rs.getFloat(18))));             //  no es el valor correcto, el correcto lo obtengo mas adelante
                integrante.setTasaIntCompenFormateado(formateador.format((double)(rs.getFloat(19))));
                integrante.setTasaIntMoratFormateado(formateador.format((double)(rs.getFloat(20))));
                integrante.setCodCliente(rs.getInt(21));
                integrante.setFlag_OrdenPago(rs.getInt(22));
                integrante.setFlag_Liquidacion(rs.getInt(23));
                integrante.setFlag_Cronograma(rs.getInt(24));
                integrante.setFlag_Anexo(rs.getInt(25));
                integrante.setFlag_Cadena(rs.getInt(26));
                integrante.setTipo_credito(rs.getString(27)!=null?rs.getString(27):"");
                integrante.setFlag_ITF(rs.getString(28));
                integrante.setTipoCultivo(rs.getString(29));    //  Agregado 01/06/2010, ='1000' => PEA
                integrante.setCompAseguradora(rs.getString(30)!=null?rs.getString(30):"");  //  Pase Produc. 14/03/2011
//                integrante.setNumeroPeriodicidad(rs.getString(31)!=null?rs.getString(31):"");  //  Pase Produc. 27/06/2011 Mostrar periodicidad en cronograma
//                integrante.setTerminoPeriodicidad(rs.getString(32)!=null?rs.getString(32):"");  //  Pase Produc. 27/06/2011 Mostrar periodicidad en cronograma
                integrante.setNumeroPeriodicidad("");  //  Pase Produc. 27/06/2011 Mostrar periodicidad en cronograma
                integrante.setTerminoPeriodicidad("");  //  Pase Produc. 27/06/2011 Mostrar periodicidad en cronograma
                
                integrante.setFechaImpresionOP(UtilFunciones.FechaActual());
                integrante.setHoraImpresionOP(UtilFunciones.HoraActual());
                integrante.setTasaCostEfectAnualFormateado(formateador.format((double)(rs.getFloat(31))));
                integrante.setFlgPortes(rs.getString(32)!=null?rs.getString(32):"");    //  Flag que indica si aplica portes, 0 :no desea, 1 :x correo, 2 :impreso
                integrante.setMntPortes(rs.getFloat(33));
                integrante.setEsVentanilla(rs.getInt(37));
                integrante.setPoliza(rs.getString(38));
                integrante.setSegAgricolaCompania(rs.getString(39));
                integrante.setSegAgricolaPoliza(rs.getString(40));
                integrante.setMontoFifppa(rs.getFloat(41));
                integrante.setMontoFifppaFormat(formateador.format((double)(rs.getFloat(41))));
                integrante.setTasaPromocional(rs.getFloat(42));
                integrante.setTasaPromocionalFormat(formateador.format((double)(rs.getFloat(42))));
                
                integrante.setTasaDesgravamen(rs.getFloat(43));
                integrante.setTasaDesgravamenFormat(formateador.format((double)(rs.getFloat(43))));
                integrante.setTasaAgricola(rs.getFloat(44));
                
                if(rs.getFloat(44) > 0)
                {
                    integrante.setTasaAgricolaFormat(formateador.format((double)(rs.getFloat(44)))+" %");
                }
                else
                {
                    integrante.setTasaAgricolaFormat("");
                }
                    
                
                
                integrante.setEstadoCivil(rs.getString(45));
//                System.out.println("----> Seguros: TasaDesgravamen="+rs.getFloat(43)+ "__" + formateador.format((double)(rs.getFloat(43))) +"...TasaAgricola="+rs.getFloat(44)+"..."+formateador.format((double)(rs.getFloat(44)))+"...");
                
                //                OBTENER PERIODICIDAD
                proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT2(?,?) }");
                proc.setInt(1, codCadena);
                proc.setString(2, rs.getString(3).trim());
                ResultSet rs2 = (ResultSet) proc.executeQuery();
                
                if(rs2.next()) {
                    integrante.setNomOficinaDeCobro(rs2.getString(1).trim()+" "+rs2.getString(2).trim());
                    integrante.setDirecOficinaDeCobro(rs2.getString(3).trim());
                    codActividadEconomica = rs2.getString(4).trim();
                }
                rs2.close();
                
                if(codActividadEconomica.length()<6) {
                    for(int g=codActividadEconomica.length(); g<6;g++) {
                        codActividadEconomica = "0"+codActividadEconomica;
                    }
                }
                
                //  Obtener detalle de desembolso para Liquidacion
    
                proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT3(?,?) }");
                proc.setLong(1, Long.parseLong(integrante.getNumPrestamo()));
                proc.setInt(2, numDesembolso);
                rs2 = (ResultSet) proc.executeQuery();
                
                detalleDesembolsoVector = new wlDetalleDesembolsoArrayBean();
                
                while(rs2.next()) {
                    detalleDesembolsoBean = new wlDetalleDesembolsoBean();
                    detalleDesembolsoBean.setConcepto(rs2.getString(1));
                    detalleDesembolsoBean.setMonto(rs2.getFloat(2));
                    detalleDesembolsoBean.setMontoFormateado(formateador.format((double)(rs2.getFloat(2))));
                    netoRecibidoCalculado = netoRecibidoCalculado + rs2.getFloat(2);
                    detalleDesembolsoVector.add(detalleDesembolsoBean);
//                    integrante.setDetalleDesembolsoVector(detalleDesembolsoVector);
                }
                integrante.setDetalleDesembolsoVector(detalleDesembolsoVector);     // si no hay detalle de desembolso evito q llege null al servlet
                integrante.setNetoRecibidoCalculadoFormateado(formateador.format((double)(integrante.getMontoDesembolso()-netoRecibidoCalculado)));
                rs2.close();
                //  Obtener cronograma de pagos
                
                String sql4 = null;
                String aux = integrante.getTipo_credito().trim();
                float itf = ObtenerFactorITF(conn);
                if((integrante.getTipo_credito()!=null)&&(!integrante.getTipo_credito().trim().equals(""))&&(integrante.getTipo_credito().trim().equals("MAT"))&& (numDesembolso==1))                
                    sql4="select D.dlppnu, D.dlpccy, (D.dlpppm + D.dlpipm + D.dlppia) MNTO_CUOTA, "
                            + "D.dlpppm CAPITAL, D.dlpipm INTERES, D.dlppia MORA, "
                            + "COALESCE((SELECT SUM(COALESCE(DLSAMT, 0)) "
                            + "FROM AGRCYFILES.DLSDE K "
                            + "WHERE K.DLSACC = D.DLPACC AND K.DLSPDY = D.dlppdy AND K.DLSPDM = D.dlppdm AND K.DLSPDD = D.dlppdd AND K.DLSTYP=1), 0) ITF, "
                            + "D.dlppdy+2000, D.dlppdm, D.dlppdd, D.dlpcom, COALESCE(P.DLPPCR, 0) PERIODICIDAD, "
                            + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE H WHERE H.DLSACC = D.DLPACC AND H.DLSPDY = D.dlppdy AND H.DLSPDM = D.dlppdm AND H.DLSPDD = D.dlppdd AND H.DLSTYP=3 AND H.DLSNAR='Seg.Agricola'), 0) SEG_AGRICOLA, "
                            + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE I WHERE I.DLSACC = D.DLPACC AND I.DLSPDY = D.dlppdy AND I.DLSPDM = D.dlppdm AND I.DLSPDD = D.dlppdd AND I.DLSTYP=3 AND I.DLSNAR='Desgravamen'), 0) DESGRAVAMEN, "
                            + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE J WHERE J.DLSACC = D.DLPACC AND J.DLSPDY = D.dlppdy AND J.DLSPDM = D.dlppdm AND J.DLSPDD = D.dlppdd AND J.DLSTYP=2), 0) ASISTEC "
                            + "from agrcyfiles.dlpmtcro D left outer join agrcyfiles.pcrlp P on  P.DLPACC=D.DLPACC and P.dlppnu = D.dlppnu "
                            + "where D.dlpacc="+integrante.getNumPrestamo()+" order by D.dlppnu";                                    
                else
                    if((integrante.getTipo_credito()!=null)&&(!integrante.getTipo_credito().trim().equals(""))&&(integrante.getFlag_ITF()!=null)&&(!integrante.getFlag_ITF().trim().equals(""))&&(integrante.getFlag_ITF().trim().equalsIgnoreCase("S")))
                        sql4="select D.dlppnu, D.dlpccy, (D.dlpppm+D.dlpipm+ D.dlppia + D.dlpcom), D.dlpppm, D.dlpipm, D.dlppia, 0 ITF, D.dlppdy+2000, " +
                                "D.dlppdm, D.dlppdd, D.dlpcom, COALESCE(P.DLPPCR, 0) PERIODICIDAD, " +
                                "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE H WHERE H.DLSACC = D.DLPACC AND H.DLSPDY = D.dlppdy AND H.DLSPDM = D.dlppdm AND H.DLSPDD = D.dlppdd AND H.DLSTYP=3 AND H.DLSNAR='Seg.Agricola'), 0) SEG_AGRICOLA, "
                                + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE I WHERE I.DLSACC = D.DLPACC AND I.DLSPDY = D.dlppdy AND I.DLSPDM = D.dlppdm AND I.DLSPDD = D.dlppdd AND I.DLSTYP=3 AND I.DLSNAR='Desgravamen'), 0) DESGRAVAMEN, "
                                + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE J WHERE J.DLSACC = D.DLPACC AND J.DLSPDY = D.dlppdy AND J.DLSPDM = D.dlppdm AND J.DLSPDD = D.dlppdd AND J.DLSTYP=2), 0) ASISTEC   " +
                                "from agrcyfiles.dlpmt D left outer join agrcyfiles.pcrlp P on  P.DLPACC=D.DLPACC and P.dlppnu = D.dlppnu " +
                                "where D.dlpacc="+integrante.getNumPrestamo()+" order by D.dlppnu";
                    else {
                    
                    sql4="SELECT D.dlppnu, D.dlpccy, (D.dlpppm + D.dlpipm + D.dlppia) MNTO_CUOTA,  "
                            + "D.dlpppm CAPITAL, D.dlpipm INTERES, D.dlppia MORA, "
                            + "COALESCE((SELECT SUM(COALESCE(DLSAMT, 0)) FROM AGRCYFILES.DLSDE K WHERE K.DLSACC = D.DLPACC AND K.DLSPDY = D.dlppdy AND K.DLSPDM = D.dlppdm AND K.DLSPDD = D.dlppdd AND K.DLSTYP=1), 0) ITF, "
                            + "D.dlppdy+2000, D.dlppdm, D.dlppdd, D.dlpcom, COALESCE(P.DLPPCR, 0) PERIODICIDAD, "
                            + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE H WHERE H.DLSACC = D.DLPACC AND H.DLSPDY = D.dlppdy AND H.DLSPDM = D.dlppdm AND H.DLSPDD = D.dlppdd AND H.DLSTYP=3 AND H.DLSNAR='Seg.Agricola'), 0) SEG_AGRICOLA, "
                            + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE I WHERE I.DLSACC = D.DLPACC AND I.DLSPDY = D.dlppdy AND I.DLSPDM = D.dlppdm AND I.DLSPDD = D.dlppdd AND I.DLSTYP=3 AND I.DLSNAR='Desgravamen'), 0) DESGRAVAMEN, "
                            + "COALESCE((SELECT DLSAMT FROM AGRCYFILES.DLSDE J WHERE J.DLSACC = D.DLPACC AND J.DLSPDY = D.dlppdy AND J.DLSPDM = D.dlppdm AND J.DLSPDD = D.dlppdd AND J.DLSTYP=2), 0) ASISTEC   "
                            + "from agrcyfiles.dlpmt D left outer join agrcyfiles.pcrlp P on  P.DLPACC=D.DLPACC and P.dlppnu = D.dlppnu "
                            + "where D.dlpacc="+integrante.getNumPrestamo()+" order by D.dlppnu";
                    }
                //MA: INVOCAR A LIBSTRP.SP_PD_OBTENERDATOSXCLIENTE_SELECT4(IN VI_QUERY VARCHAR(5000))
                //rs4= stmt3.executeQuery(sql4);
                System.out.println("--Cronograma:--------------->>>>>####"+sql4);
                proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT4(?) }");
                proc.setString(1, sql4);
                rs2 = (ResultSet) proc.executeQuery();
                
                cuotas = new wlCuotasArrayBean();
                
                double dtotalCapital=0;
                double dtotalInteres=0;
                double dtotalMora=0;
                double dtotalITF=0;
                double dtotalOtros=0;
                double dtotalCuota=0;
                double dtotalSegAgricola=0;
                double dtotalSegDesgrav=0;
                double dtotalAsisTecnica=0;
                
                while(rs2.next()) {
                    cuota = new wlCuotasBean();
                    cuota.setNumCuota(rs2.getInt(1));

                    if(rs2.getString(2)!=null &&rs2.getString(2).equals("PEN"))
                        cuota.setMonedaCuotas("SOLES");
                    else
                        if(rs2.getString(2)!=null &&rs2.getString(2).equals("USD"))
                            cuota.setMonedaCuotas("DOLARES");
                    
//                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2") && rs2.getFloat(11)==0)
//                        cuota.setMontoCuota(formateador.format((double)(rs2.getFloat(3) + integrante.getMntPortes())));
//                    else
//                        cuota.setMontoCuota(formateador.format((double)(rs2.getFloat(3))));
                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2"))
                        cuota.setMontoCuota(formateador.format((double)(rs2.getFloat(3) + integrante.getMntPortes() + rs2.getFloat(7) + rs2.getFloat(13) + rs2.getFloat(14) + rs2.getFloat(15))));
                    else
                        cuota.setMontoCuota(formateador.format((double)(rs2.getFloat(3)+ rs2.getFloat(7) + rs2.getFloat(13) + rs2.getFloat(14) + rs2.getFloat(15))));
                    
                    cuota.setCapital(formateador.format((double)(rs2.getFloat(4))));
                    cuota.setInteres(formateador.format((double)(rs2.getFloat(5))));
                    cuota.setMora(formateador.format((double)(rs2.getFloat(6))));
                    cuota.setItf(formateador.format((double)(rs2.getFloat(7))));
//                    cuota.setOtros("0.0");
                    cuota.setFechaVencimiento(FormateaFecha(rs2.getInt(10), rs2.getInt(9), rs2.getInt(8)));
                    
//                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2") && rs2.getFloat(11)==0)
                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2"))
                        cuota.setOtros(formateador.format((double)(integrante.getMntPortes())));
                    else
                        cuota.setOtros(formateador.format(0));
//                    cuota.setOtros(formateador.format((double)(rs2.getFloat(11))));
                    
//                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2") && rs2.getFloat(11)==0)
                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2"))
                        dtotalCuota +=rs2.getFloat(3) + integrante.getMntPortes() + rs2.getFloat(7) + rs2.getFloat(13) + rs2.getFloat(14) + rs2.getFloat(15);
                    else
                        dtotalCuota +=rs2.getFloat(3) + rs2.getFloat(7) + rs2.getFloat(13) + rs2.getFloat(14) + rs2.getFloat(15);
                    
                    dtotalCapital += rs2.getFloat(4);
                    dtotalInteres += rs2.getFloat(5);
                    dtotalMora += rs2.getFloat(6);
                    dtotalITF += rs2.getFloat(7);
//                    dtotalOtros = 0;
//                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2") && rs2.getFloat(11)==0)
                    if(integrante.getFlgPortes()!=null && integrante.getFlgPortes().trim().equals("2"))
//                        dtotalOtros += rs2.getFloat(11) + integrante.getMntPortes();
                        dtotalOtros += integrante.getMntPortes();
                    else
//                        dtotalOtros += rs2.getFloat(11);
                        dtotalOtros += 0;
                    
                    cuota.setPeriodicidad(rs2.getInt(12));
                    
                    cuota.setSegAgricola(formateador.format((double)(rs2.getFloat(13))));
                    cuota.setSegDesgravamen(formateador.format((double)(rs2.getFloat(14))));
                    cuota.setAsisTecnica(formateador.format((double)(rs2.getFloat(15))));
                    
                    dtotalSegAgricola += rs2.getFloat(13);
                    dtotalSegDesgrav += rs2.getFloat(14);
                    dtotalAsisTecnica += rs2.getFloat(15);
                    
                    cuotas.add(cuota);
                }
                if(cuotas.size()>0) {
                    cuota = new wlCuotasBean();
                    cuota.setMontoCuota(formateador.format(dtotalCuota));
                    cuota.setCapital(formateador.format(dtotalCapital));
                    cuota.setInteres(formateador.format(dtotalInteres));
                    cuota.setMora(formateador.format(dtotalMora));
                    cuota.setItf(formateador.format(dtotalITF));
//                    cuota.setOtros("0.0");
                    cuota.setOtros(formateador.format(dtotalOtros));
                    cuota.setFechaVencimiento("Montos Totales");
                    cuota.setPeriodicidad(0);
                    cuota.setSegAgricola(formateador.format(dtotalSegAgricola));
                    cuota.setSegDesgravamen(formateador.format(dtotalSegDesgrav));
                    cuota.setAsisTecnica(formateador.format(dtotalAsisTecnica));
                    
                    cuotas.add(cuota);
                }
                
                integrante.setCuotas(cuotas);
                
                if(cuotas.size()>1)
                    integrante.setNumCuotas(cuotas.size() - 1);     //  Descontando la línea de totales.
                else
                    integrante.setNumCuotas(cuotas.size());
                
                //  Obtener plan de desembolso
                
                if(integrante.getTipoCultivo()!=null && integrante.getTipoCultivo().trim().equals("1000")) {

                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT5(?) }");
                    proc.setLong(1, Long.parseLong(integrante.getNumPrestamo()));
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    desembolsos = new wlDesembolsosArrayBean();
                    while(rs2.next()) {
                        desembolso = new wlDesembolsosBean();
                        desembolso.setCostoProduccion(rs2.getFloat(3));
                        desembolso.setCostoProduccionFormateado(rs2.getFloat(3)>0?formateador.format((double)(rs2.getFloat(3))):"");
                        desembolso.setGatoAbogado(rs2.getFloat(4));
                        desembolso.setGatoAbogadoFormateado(rs2.getFloat(4)>0?formateador.format((double)(rs2.getFloat(4))):"");
                        desembolso.setGastoNotarial(rs2.getFloat(5));
                        desembolso.setGastoNotarialFormateado(rs2.getFloat(5)>0?formateador.format((double)(rs2.getFloat(5))):"");
                        desembolso.setPagoOperador(rs2.getFloat(6));
                        desembolso.setPagoOperadorFormateado(rs2.getFloat(6)>0?formateador.format((double)(rs2.getFloat(6))):"");
                        desembolso.setSeguroDesgrav(rs2.getFloat(7));
                        desembolso.setSeguroDesgravFormateado(rs2.getFloat(7)>0?formateador.format((double)(rs2.getFloat(7))):"");
                        desembolso.setComision(rs2.getFloat(8));
                        desembolso.setComisionFormateado(rs2.getFloat(8)>0?formateador.format((double)(rs2.getFloat(8))):"");
                        desembolso.setItf(rs2.getFloat(9));
                        desembolso.setItfFormateado(rs2.getFloat(9)>0?formateador.format((double)(rs2.getFloat(9))):"");
                        desembolso.setMontoDesembolso(rs2.getFloat(10));
                        desembolso.setMontoDesembolsoFormateado(rs2.getFloat(10)>0?formateador.format((double)(rs2.getFloat(10))):"");
                        montoPrestamo = montoPrestamo + rs2.getFloat(10);
                        desembolsos.add(desembolso);
                    }
                    rs2.close();
                } else {
                    //MA: REEMPLAZAR CON LIBSTRP.SP_PD_OBTENERDATOSXCLIENTE_SELECT6
                    /*
                    sql5="SELECT PDISEC, PDIDID, PDIDIM, PDIDIY, PDIDFD, PDIDFM, PDIDFY, PDIMNP " +
                        "FROM agrcyfiles.cdpdi WHERE PdiCAD ="+codCadena+" anD PDIIDN='"+integrante.getNumDocumento()+"' ORDER BY PDISEC";
                     
                    rs5=stmt3.executeQuery(sql5);
                     */
                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT6(?,?) }");
                    proc.setInt(1, codCadena);
                    proc.setString(2, integrante.getNumDocumento());
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    desembolsos = new wlDesembolsosArrayBean();
                    while(rs2.next()) {
                        desembolso = new wlDesembolsosBean();
                        desembolso.setFechaInicio(FormateaFecha(rs2.getInt(2), rs2.getInt(3),rs2.getInt(4)));
                        desembolso.setFechaFin(FormateaFecha(rs2.getInt(5), rs2.getInt(6),rs2.getInt(7)));
                        desembolso.setMontoDesembolso(rs2.getFloat(8));
                        desembolso.setMontoDesembolsoFormateado(formateador.format((double)(rs2.getFloat(8))));
                        montoPrestamo = montoPrestamo + rs2.getFloat(8);
                        desembolsos.add(desembolso);
                    }
                    rs2.close();
                }
                
                integrante.setPlanDesembolsos(desembolsos);
                integrante.setMontoPrestamoFormateado(formateador.format((double)(montoPrestamo)));
                
                //  Obtener datos adicionales del cliente para el anexo, si es PEA
                
                if(integrante.getTipoCultivo()!=null && integrante.getTipoCultivo().trim().equals("1000")) {

                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT7(?,?) }");
                    proc.setString(1, integrante.getTipoDocumento().trim());
                    proc.setString(2, integrante.getNumDocumento());
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    if(rs2.next()) {
                        if(rs2.getString(1)!=null) nombConyuge1=rs2.getString(1).trim(); else nombConyuge1="";
                        if(rs2.getString(2)!=null) nombConyuge2=rs2.getString(2).trim(); else nombConyuge2="";
                        if(rs2.getString(3)!=null) apeConyuge1=rs2.getString(3).trim(); else apeConyuge1="";
                        if(rs2.getString(4)!=null) apeConyuge2=rs2.getString(4).trim(); else apeConyuge2="";
                        if(rs2.getString(5)!=null) tipoDocConyuge=rs2.getString(5).trim(); else tipoDocConyuge="";
                        if(rs2.getString(6)!=null) numDocConyuge=rs2.getString(6).trim(); else numDocConyuge="";
                        if(rs2.getString(7)!=null) ubigeoCliente=rs2.getString(7).trim(); else ubigeoCliente="";

                        integrante.setNombConyuge(nombConyuge1+" "+nombConyuge2+" "+apeConyuge1+" "+apeConyuge2);
                        integrante.setTipoDocumentoCony(tipoDocConyuge);
                        integrante.setNumDocumentoCony(numDocConyuge);
                        integrante.setUbigeoCliente(ubigeoCliente);

                        integrante.setReferCliente("");
                        integrante.setTasaComisionDesembolso("0");
                        integrante.setActividadFinanciar("");
                        integrante.setNomAbogado("");
                        integrante.setClienteDepartamento(rs2.getString(24));
                        integrante.setClienteProvincia(rs2.getString(25));
                        integrante.setClienteDistrito(rs2.getString(26));
                        integrante.setEsXVentanillaObligatorio(rs2.getString(27));
                    } else {
                        integrante.setNombConyuge("");
                        integrante.setTipoDocumentoCony("");
                        integrante.setNumDocumentoCony("");
                        integrante.setUbigeoCliente("");
                        integrante.setReferCliente("");
                        integrante.setTasaComisionDesembolso("0");
                        integrante.setActividadFinanciar("");
                        integrante.setNomAbogado("");
                        integrante.setClienteDepartamento("");
                        integrante.setClienteProvincia("");
                        integrante.setClienteDistrito("");
                        integrante.setEsXVentanillaObligatorio("0");
                    }
                    rs2.close();
                    
                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT8(?) }");
                    proc.setLong(1, Long.parseLong(integrante.getNumPrestamo()));
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    if(rs2.next()) {
                        if(rs2.getString(1)!=null) unidProduccion=rs2.getString(1).trim(); else unidProduccion="";
                        cntProduccion = formateador.format((double)(rs2.getFloat(2)));
                        if(rs2.getString(4)!=null) nombCadena1=rs2.getString(4).trim(); else nombCadena1="";
//                        if(rs10.getString(15)!=null) nombCadena2=rs10.getString(15).trim(); else nombCadena2="";
                        if(rs2.getString(5)!=null) tipoDocOperador=rs2.getString(5).trim(); else tipoDocOperador="";
                        if(rs2.getString(6)!=null) numDocOperador=rs2.getString(6).trim(); else numDocOperador="";
                        if(rs2.getString(7)!=null) nombOperador=rs2.getString(7).trim(); else nombOperador="";
                        if(rs2.getString(8)!=null) nomAbogado=rs2.getString(8).trim(); else nomAbogado="";
                        
                        integrante.setUnidProduccion(unidProduccion);
                        integrante.setCntProduccionFormateada(cntProduccion);
//                        integrante.setCodcadena(rs10.getString(3));
                        integrante.setNombCadena(rs2.getString(3)+"  "+nombCadena1);
                        integrante.setNombOperador(nombOperador);
                        integrante.setTipoDocumentoOper(tipoDocOperador);
                        integrante.setNumDocumentoOper(numDocOperador);
                        integrante.setNomAbogado(nomAbogado);
                    } else {
                        integrante.setUnidProduccion("");
                        integrante.setCntProduccionFormateada("");
                        integrante.setNombCadena("");
                        integrante.setNombOperador("");
                        integrante.setTipoDocumentoOper("");
                        integrante.setNumDocumentoOper("");
                        integrante.setNomAbogado("");
                    }
                    rs2.close();
                    
                } else {

                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT9(?,?,?,?) }");
                    proc.setInt(1, codCadena);
                    proc.setString(2, integrante.getNumDocumento().trim());
                    proc.setString(3, codActividadEconomica.trim());
                    proc.setString(4, usuario);
                    
                    System.out.println("===>PostDesembolso: codCadena:"+codCadena+" Documento:"+integrante.getNumDocumento().trim()+" Actividad economica:"+codActividadEconomica.trim()+" Usuario:"+usuario);
                    
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    if(rs2.next()) {
                        if(rs2.getString(1)!=null) nombConyuge1=rs2.getString(1).trim(); else nombConyuge1="";
                        if(rs2.getString(2)!=null) nombConyuge2=rs2.getString(2).trim(); else nombConyuge2="";
                        if(rs2.getString(3)!=null) apeConyuge1=rs2.getString(3).trim(); else apeConyuge1="";
                        if(rs2.getString(4)!=null) apeConyuge2=rs2.getString(4).trim(); else apeConyuge2="";
                        if(rs2.getString(5)!=null) tipoDocConyuge=rs2.getString(5).trim(); else tipoDocConyuge="";
                        if(rs2.getString(6)!=null) numDocConyuge=rs2.getString(6).trim(); else numDocConyuge="";
                        if(rs2.getString(7)!=null) ubigeoCliente=rs2.getString(7).trim(); else ubigeoCliente="";
                        if(rs2.getString(8)!=null) nombPredio=rs2.getString(8).trim(); else nombPredio="";
                        if(rs2.getString(9)!=null) direcPredio=rs2.getString(9).trim(); else direcPredio="";
                        if(rs2.getString(10)!=null) referPredio=rs2.getString(10).trim(); else referPredio="";
                        if(rs2.getString(11)!=null) ubigeoPredio=rs2.getString(11).trim(); else ubigeoPredio="";
                        if(rs2.getString(12)!=null) unidProduccion=rs2.getString(12).trim(); else unidProduccion="";
                        cntProduccion = formateador.format((double)(rs2.getFloat(13)));
                        if(rs2.getString(14)!=null) nombCadena1=rs2.getString(14).trim(); else nombCadena1="";
                        if(rs2.getString(15)!=null) nombCadena2=rs2.getString(15).trim(); else nombCadena2="";
                        if(rs2.getString(16)!=null) nombOperador=rs2.getString(16).trim(); else nombOperador="";
                        if(rs2.getString(17)!=null) tipoDocOperador=rs2.getString(17).trim(); else tipoDocOperador="";
                        if(rs2.getString(18)!=null) numDocOperador=rs2.getString(18).trim(); else numDocOperador="";
                        if(rs2.getString(19)!=null) refCliente1=rs2.getString(19).trim(); else refCliente1="";
                        if(rs2.getString(20)!=null) refCliente2=rs2.getString(20).trim(); else refCliente2="";
                        comisionDesemb = formateador.format((double)(rs2.getFloat(21)));
                        if(rs2.getString(23)!=null) nombActividadEconomica=rs2.getString(23).trim(); else nombActividadEconomica="";
                        //*
                        if(rs2.getString(22)!=null) nomAbogado=rs2.getString(22).trim(); else nomAbogado="";
                        //*
                        if(rs2.getString(24)!=null) clienteDepartamento=rs2.getString(24).trim(); else clienteDepartamento="";
                        if(rs2.getString(25)!=null) clienteProvincia=rs2.getString(25).trim(); else clienteProvincia="";
                        if(rs2.getString(26)!=null) clienteDistrito=rs2.getString(26).trim(); else clienteDistrito="";
                        
                        integrante.setNombConyuge(nombConyuge1+" "+nombConyuge2+" "+apeConyuge1+" "+apeConyuge2);
                        integrante.setTipoDocumentoCony(tipoDocConyuge);
                        integrante.setNumDocumentoCony(numDocConyuge);
                        integrante.setUbigeoCliente(ubigeoCliente);
                        integrante.setNombPredio(nombPredio);
                        integrante.setDirecPredio(direcPredio);
                        integrante.setReferPredio(referPredio);
                        integrante.setUbigeoPredio(ubigeoPredio);
                        integrante.setUnidProduccion(unidProduccion);
                        integrante.setCntProduccionFormateada(cntProduccion);
                        integrante.setCodcadena(codCadena);
                        integrante.setNombCadena(nombCadena1+" "+nombCadena2);
                        integrante.setNombOperador(nombOperador);
                        integrante.setTipoDocumentoOper(tipoDocOperador);
                        integrante.setNumDocumentoOper(numDocOperador);
                        integrante.setReferCliente(refCliente1+" "+refCliente2);
                        integrante.setTasaComisionDesembolso(comisionDesemb);
                        integrante.setActividadFinanciar(nombActividadEconomica);
                        integrante.setNomAbogado(nomAbogado);
                        integrante.setClienteDepartamento(rs2.getString(24));
                        integrante.setClienteProvincia(rs2.getString(25));
                        integrante.setClienteDistrito(rs2.getString(26));
                        integrante.setEsXVentanillaObligatorio(rs2.getString(27));
                    } else {
                        integrante.setNombConyuge("");
                        integrante.setTipoDocumentoCony("");
                        integrante.setNumDocumentoCony("");
                        integrante.setUbigeoCliente("");
                        integrante.setNombPredio("");
                        integrante.setDirecPredio("");
                        integrante.setReferPredio("");
                        integrante.setUbigeoPredio("");
                        integrante.setUnidProduccion("");
                        integrante.setCntProduccionFormateada("");
                        integrante.setCodcadena(0);
                        integrante.setNombCadena("");
                        integrante.setNombOperador("");
                        integrante.setTipoDocumentoOper("");
                        integrante.setNumDocumentoOper("");
                        integrante.setReferCliente("");
                        integrante.setTasaComisionDesembolso("");
                        integrante.setActividadFinanciar("");
                        integrante.setNomAbogado("");
                        integrante.setClienteDepartamento("");
                        integrante.setClienteProvincia("");
                        integrante.setClienteDistrito("");
                        integrante.setEsXVentanillaObligatorio("0");
                    }
                    rs2.close();
                }
                
                //System.out.println("SQL6="+sql6);
                
                
                //  Obtener relacion de garantias
                
                if(integrante.getTipoCultivo()!=null && integrante.getTipoCultivo().trim().equals("1000")) {

                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT10(?) }");
                    proc.setLong(1, Long.parseLong(integrante.getNumPrestamo()));
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    garantias = new wlGarantiasArrayBean();
                    
                    while(rs2.next()) {
                        garantia = new wlGarantiasBean();
                        garantia.setTipo(rs2.getString(3));
                        garantia.setDescripcion(rs2.getString(4));
                        garantia.setMoneda(rs2.getString(5));   //  PEA trabaja en soles
                        garantia.setImporte(formateador.format((double)(rs2.getFloat(6)))); //  Valor de Realización
                        garantias.add(garantia);
                    }
                    integrante.setGarantias(garantias);
                    rs2.close();
                } else {
                    //MA: REEMPLAZAR CON LIBSTRP.SP_PD_OBTENERDATOSXCLIENTE_SELECT11
                    /*
                    sql7="SELECT roctyp, rocdes, rocccy, rocfaa FROM agrcyfiles.cdcol WHERE ROCCAD ="+codCadena+" and ROCIDN ='"+integrante.getNumDocumento().trim()+"'";
                    rs7=stmt3.executeQuery(sql7);
                     */
                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT11(?,?) }");
                    proc.setInt(1, codCadena);
                    proc.setString(2, integrante.getNumDocumento().trim());
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    garantias = new wlGarantiasArrayBean();
                    
                    while(rs2.next()) {
                        garantia = new wlGarantiasBean();
                        garantia.setTipo(rs2.getString(1));
                        garantia.setDescripcion(rs2.getString(2));
                        garantia.setMoneda(rs2.getString(3));
                        garantia.setImporte(formateador.format((double)(rs2.getFloat(4))));
                        garantias.add(garantia);
                    }
                    integrante.setGarantias(garantias);
                    rs2.close();
                }
                
                
                //  Obtener Capital Adeudado
                
                proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT12(?) }");
                proc.setLong(1, Long.parseLong(integrante.getNumPrestamo()));
                rs2 = (ResultSet) proc.executeQuery();
                
                if((rs2.next()))
                    integrante.setCapitalAdeudado(formateador.format((double)(rs2.getFloat(1))));
                else
                    integrante.setCapitalAdeudado(formateador.format((double)(0)));
                
                rs2.close();
                
                //  Obtener departamento, provincia y distrito del predio
                
                if(integrante.getTipoCultivo()!=null && integrante.getTipoCultivo().trim().equals("1000")) {

                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT13(?) }");
                    proc.setLong(1, Long.parseLong(integrante.getNumPrestamo()));
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    if(rs2.next()) {
                        if(rs2.getString(1)!=null) direcPredio=rs2.getString(1).trim(); else direcPredio="";
                        if(rs2.getString(2)!=null) referPredio=rs2.getString(2).trim(); else referPredio="";
                        if(rs2.getString(3)!=null) ubigeoPredio=rs2.getString(3).trim(); else ubigeoPredio="";
                        integrante.setNombPredio("");
                        integrante.setDirecPredio(direcPredio);
                        integrante.setReferPredio(referPredio);
                        integrante.setUbigeoPredio(ubigeoPredio);
                        integrante.setPredioDepartamento(rs2.getString(4));
                        integrante.setPredioProvincia(rs2.getString(5));
                        integrante.setPredioDistrito(rs2.getString(6));
                    } else {
                        integrante.setNombPredio(" ");
                        integrante.setDirecPredio(" ");
                        integrante.setReferPredio(" ");
                        integrante.setUbigeoPredio(" ");
                        integrante.setPredioDepartamento(" ");
                        integrante.setPredioProvincia(" ");
                        integrante.setPredioDistrito(" ");
                    }
                    rs2.close();
                } else {
                    //MA: REEMPLAZAR CON LIBSTRP.SP_PD_OBTENERDATOSXCLIENTE_SELECT14
                    /*
                    sql9="SELECT DEPARTAMENTO, PROVINCIA, DISTRITO FROM agrcyfiles.ubigeo WHERE UBIGEO ='"+integrante.getUbigeoPredio()+"'";
                    rs9 = stmt3.executeQuery(sql9);
                     */
                    proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERDATOSXCLIENTE_SELECT14(?) }");
                    proc.setString(1, integrante.getUbigeoPredio());
                    rs2 = (ResultSet) proc.executeQuery();
                    
                    if(rs2.next()) {
                        integrante.setPredioDepartamento(rs2.getString(1));
                        integrante.setPredioProvincia(rs2.getString(2));
                        integrante.setPredioDistrito(rs2.getString(3));
                    } else {
                        integrante.setPredioDepartamento("");
                        integrante.setPredioProvincia("");
                        integrante.setPredioDistrito("");
                    }
                    rs2.close();
                }
                
                integrantes.add(integrante);
            }

            if(rs!=null){rs.close();}
            if(conn!=null){pool.cierraConexion(conn);}
        } catch(Exception e) {
            try {
                if(rs!=null){rs.close();}
                if(conn!=null){pool.cierraConexion(conn);}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ObtenerDatosXCliente() : "+e2.getMessage()+", "+e2.getCause()+", "+e2.getLocalizedMessage()+", "+e2.getStackTrace()+", "+e2.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint-->wlInicialDispatcher-->ObtenerDatosXCliente(): "+e.toString());
        }
        return integrantes;
    }
    
    public void RegistraConsulta(String usuario, String nombre, int tipo_usr, String menu, int opcion) {
        Statement stmt = null;
        try {
            conn = ProveedorSQL.getConnection();
            stmt = conn.createStatement();
            
            String fecha = UtilFunciones.FechaActual();
            String hora = UtilFunciones.HoraActual();
            String sql="insert into APWWeblog (usuario, fecha, hora, descripcion, tipo, menu, opcion) " +
                    "values('"+usuario.trim()+"', '"+fecha.trim()+"', '"+hora.trim()+"', '"+nombre+"', "+tipo_usr+", '"+menu+"', "+opcion+")";
            stmt.executeUpdate(sql);
            if(stmt!=null){ stmt.close();}
            if(conn!=null){ conn.close();}
        } catch(Exception e) {
            try {
                if(stmt!=null){ stmt.close();}
                if(conn!=null){ conn.close();}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->RegistraConsulta() : "+e.getMessage()+", "+e.getCause()+", "+e.getLocalizedMessage()+", "+e.getStackTrace()+", "+e.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->RegistraConsulta() : "+e.getMessage());
        }
    }
    
        public void RegistraLogPrint(String usuario, String nombre, String numCredito, int numDesembolso, int flagOrdenPago, int flagLiquidacion, int flagCronograma, int flagHojaResumen) {
        Statement stmt = null;
        try {
            conn = ProveedorSQL.getConnection();
            stmt = conn.createStatement();
            
//            String fecha = UtilFunciones.FechaActual();
//            String hora = UtilFunciones.HoraActual();
            String sql="insert into PDLogImpresion (vUsuario, dFecha, dHora, vNombre, vNumCredito, iNumDesembolso, iOrden, iLiquidacion, iCronograma, iHojaResumen) " +
                    "values('"+usuario.trim()+"', CONVERT (date, GETDATE()), CONVERT (time, GETDATE()), '"+nombre+"', '"+numCredito+"', "+numDesembolso+", "+flagOrdenPago+", "+flagLiquidacion+", "+flagCronograma+", "+flagHojaResumen+")";
            stmt.executeUpdate(sql);
            if(stmt!=null){ stmt.close();}
            if(conn!=null){ conn.close();}
        } catch(Exception e) {
            try {
                if(stmt!=null){ stmt.close();}
                if(conn!=null){ conn.close();}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->RegistraLogPrint() : "+e.getMessage()+", "+e.getCause()+", "+e.getLocalizedMessage()+", "+e.getStackTrace()+", "+e.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->RegistraLogPrint() : "+e.getMessage());
        }
    }
    
    public float ObtenerFactorITF(Connection conn1) {
        float itf=0;
        ResultSet rs1 = null;
        try {

            CallableStatement proc1 = conn1.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_OBTENERFACTORITF(?) }");
            proc1.setString(1, "0101CADM");
            rs1 = (ResultSet) proc1.executeQuery();
            
            if(rs1.next()) {
                itf = rs1.getFloat(2);
            }
            if(rs1!=null){ rs1.close();}
        } catch(Exception e) {
            try {
                if(rs1!=null){ rs1.close();}
            } catch(Exception e2) {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->ObtenerFactorITF() : "+e.getMessage()+", "+e.getCause()+", "+e.getLocalizedMessage()+", "+e.getStackTrace()+", "+e.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->ObtenerFactorITF() : "+e.getMessage());
        }
        return itf;
    }
    
    public String FormateaFecha(int dia, int mes, int anho) {
        String s_mes ="", s_dia="";
        if(dia<10)
            s_dia = "0"+dia;
        else
            s_dia = dia+"";
        
        if(mes<10)
            s_mes = "0"+mes;
        else
            s_mes = mes+"";
        
        String fecha =s_dia+"/"+s_mes+"/"+anho;
        return fecha;
    }
    
    public String Obtener_Mensaje_Cronograma() {
        String mensaje = "";
        
        try{
            pool_SQL=PoolConexiones_SQL.getPoolConexiones();
            conn = pool_SQL.getConnection();
            //CallableStatement proc = conn.prepareCall("{ call SP_PDESEMB_SEL_MSJ_CRONOGRAMA }");
            CallableStatement proc = conn.prepareCall("{ call UP_PDS_SEL_MSJ_CRONOGRAMA }");    // Cambio de SP 16/01/2012
            rs = (ResultSet) proc.executeQuery();
            
            if(rs.next()) {
                mensaje = rs.getString(1);
            }
            if(rs!=null){rs.close();}
            if(proc!=null){proc.close();}
            pool_SQL.cierraConexion(conn);
        } catch (Exception e){
            try{
                if(rs!=null){rs.close();}
                if(conn!=null){ pool_SQL.cierraConexion(conn);}
            } catch (Exception e2){
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher-->Obtener_Mensaje_Cronograma(): "+e2.toString());
            }
            System.out.println("ERROR1 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher-->Obtener_Mensaje_Cronograma(): "+e.toString());
        }
        return mensaje;
    }
    
    //  Obtenemos el mensaje que va ser pie de pagina de la orden de pago, liquidación y del cronograma
    public String Obtener_Mensaje_Generico(String esSoloXVentanilla) {
        String mensaje = "";
        String codigo = "";
        CallableStatement proc = null;
        
        try{
            pool_SQL=PoolConexiones_SQL.getPoolConexiones();
            conn = pool_SQL.getConnection();
            //CallableStatement proc = conn.prepareCall("{ call SP_PDESEMB_SEL_MSJ_CRONOGRAMA }");
            if(esSoloXVentanilla.trim().equals("0"))
                codigo="002";
            else
                codigo="001";
                                    
            proc = conn.prepareCall("{ call UP_PD_SEL_MSJ_GENERICO(?) }");    // 
            proc.setString(1,codigo);
            rs = (ResultSet) proc.executeQuery();
            
            if(rs.next()) {
                mensaje = rs.getString(1);
            }
            if(rs!=null){rs.close();}
            if(proc!=null){proc.close();}
            pool_SQL.cierraConexion(conn);
        } catch (Exception e){
            try{
                if(rs!=null){rs.close();}
                if(conn!=null){ pool_SQL.cierraConexion(conn);}
            } catch (Exception e2){
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher-->Obtener_Mensaje_Generico(): "+e2.toString());
            }
            System.out.println("ERROR1 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher-->Obtener_Mensaje_Generico(): "+e.toString());
        }
        return mensaje;
    }
    
    public int esSoloVentanilla(String usuario, String ubigeo)
    {
        ResultSet rs=null;
        PoolConexiones pool=null;
        int esSoloVentanilla= 0;
        
        try
        {
            pool=PoolConexiones.getPoolConexiones();
            conn = pool.getConnection();
            CallableStatement proc = conn.prepareCall("{ call "+ UtilFunciones.getParametro("AS_Esquema")+".SP_PD_SEL_ESSOLOXVENTANILLA(?, ?) }");
            proc.setString(1,usuario);
            proc.setString(2,ubigeo);

            rs = (ResultSet) proc.executeQuery();
                                             
            if (rs!=null && rs.next()){
                esSoloVentanilla = rs.getInt(1);                                
            }         
            
            if(rs!=null){rs.close();}          
            if(conn!=null){ pool.cierraConexion(conn);}   
        }
        catch(Exception e)
        {
            try
            {
                if(rs!=null){rs.close();}
                if(conn!=null){ pool.cierraConexion(conn);}   
            }
            catch(Exception e2)
            {
                System.out.println("ERROR2 ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"):  PostDesembolsoPrint->wlInicialDispatcher->esSoloVentanilla() :  "+e2.getMessage()+", "+e2.getCause()+", "+e2.getLocalizedMessage()+", "+e2.getStackTrace()+", "+e2.getClass());
            }
            System.out.println("ERROR ("+UtilFunciones.FechaActual()+" - "+UtilFunciones.HoraActual()+"): PostDesembolsoPrint->wlInicialDispatcher->esSoloVentanilla() : "+e.getMessage());
        }
        return esSoloVentanilla;
    }
    
}
