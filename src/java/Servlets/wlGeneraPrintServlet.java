/*
 * wlGeneraPrintServlet.java
 *
 * Created on 24 de enero de 2008, 12:17 PM
 */

package Servlets;

//import com.itextpdf.text.Jpeg;
//import com.itextpdf.text.pdf.PdfCopy;
//import com.itextpdf.text.pdf.PdfImportedPage;
//import com.itextpdf.text.pdf.PdfReader;
//import com.itextpdf.text.pdf.PdfStamper;
import java.io.*;
//import java.net.*;

import javax.servlet.*;
import javax.servlet.http.*;

//import java.awt.Color;
import com.itextpdf.text.BaseColor;
//lowagie --> itextpdf
//import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Font;
//import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.Element;
//import com.itextpdf.text.BadElementException;
//import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Image;

import  java.util.Locale;
import java.text.NumberFormat;
import java.text.DecimalFormat;

import Beans.*;
import Controllers.*;
import Dispatchers.*;


/**
 *
 * @author wlinares
 * @version
 */
public class wlGeneraPrintServlet extends HttpServlet {
    private static final long serialVersionUID = 2788260006560387781L;
    
    /** Processes requests for both HTTP <code>GET</code> and <code>POST</code> methods.
     * @param request servlet request
     * @param response servlet response
     */ 
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        String usuario = "";
        Document document; 
        ByteArrayOutputStream baos;
        
        document = new Document(PageSize.A4, 30, 30, 28, 28);
        baos = new ByteArrayOutputStream();
        
        try {
            HttpSession session = request.getSession(true);
            wlGeneralBean objUsuario = (wlGeneralBean)session.getAttribute("objUsuario");
            usuario = objUsuario.getUsuario();
            
            wlInicialDispatcher objDispatcher = new wlInicialDispatcher();
            
            wlParametrosBean parametros = (wlParametrosBean)session.getAttribute("parametros");
            wlCadenaArrayBean cadenasXPrint = parametros.getCadenas();
            
//            int i_cadena = parametros.getCodCadena();
//            int i_desembolso = parametros.getNumDesembolso();
            String orden = parametros.getOrden();
            String liquidacion = parametros.getLiquidacion();
            String cronograma = parametros.getCronograma();
            String anexo = parametros.getAnexo();
            
            Locale locale = Locale.US;
            NumberFormat nf = NumberFormat.getNumberInstance(locale);
            String patron="###,###.00";
            DecimalFormat formateador=(DecimalFormat)nf;
            formateador.applyPattern(patron);
            
            nat numero;
            String decimales="";
                        
            PdfWriter.getInstance(document, baos);
            document.open();
            
            Rectangle borderRight = new Rectangle(0f, 0f);
//            borderRight.setBorderColorRight(Color.YELLOW);
            borderRight.setBorderColorLeft(BaseColor.BLACK);
            
            Rectangle borderLeft = new Rectangle(0f, 0f);
//            borderLeft.setBorderColorLeft(Color.YELLOW);
            borderLeft.setBorderColorRight(BaseColor.BLACK);
            
            System.out.println("GeneraPrintServlet ---inicio----->"+UtilFunciones.HoraActual());
            int i_cadena = 0,  i_desembolso = 0;
            wlIntegranteArrayBean clientes = null;
            int cont_DetalleDesembolso=0;
            int flag_docsGeneradosXSolicitud=0;
            int flag_OrdenPago=0, flag_Liquidacion=0, flag_Cronograma=0, flag_Anexo=0, flag_Cadena=0, cont_PrintAllxCliente=0;
            Font arial_normal = new Font(Font.getFamily("ARIAL"), 9);
            Font arial_negrita = new Font(Font.getFamily("ARIAL"), 9, Font.BOLD);
            Font arial_normal_10 = new Font(Font.getFamily("ARIAL"), 10);
            Font arial_negrita_10 = new Font(Font.getFamily("ARIAL"), 10, Font.BOLD);
            Font arial_normal_11 = new Font(Font.getFamily("ARIAL"), 11);
            Font arial_negrita_11 = new Font(Font.getFamily("ARIAL"), 11, Font.BOLD);
            /*<INI:R0001>: MPALACIN 23/08/2013 */
            Font arial_negrita_8 = new Font(Font.getFamily("ARIAL"), 8, Font.BOLD);
            Font arial_normal_3 = new Font(Font.getFamily("ARIAL"), 3);
            Font arial_normal_5 = new Font(Font.getFamily("ARIAL"), 5);
            Font arial_normal_7 = new Font(Font.getFamily("ARIAL"), 7);
            Font arial_normal_8 = new Font(Font.getFamily("ARIAL"), 8);
            Font arial_normal_12 = new Font(Font.getFamily("ARIAL"), 12);
            Font arial_normal_14 = new Font(Font.getFamily("ARIAL"), 14);
            /*<INI:R0001>*/
            
            for(int x=0; x<cadenasXPrint.size(); x++) {
                i_cadena = cadenasXPrint.getwlCadenaBean(x).getCodigo();
                i_desembolso = cadenasXPrint.getwlCadenaBean(x).getNumDesembolso();
                
//                clientes = new wlIntegranteArrayBean();
//                clientes = new wlInicialDispatcher().ObtenerDatosXCliente(i_cadena, i_desembolso);
//                System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 001");
                clientes = objDispatcher.ObtenerDatosXCliente(i_cadena, i_desembolso, usuario);                                                   
//                System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 002");
                if(clientes!=null && clientes.size()>0) {
                    
                    String msg = "", msgLugarDePago="";
                    wlIntegranteBean cliente = null;
                    
                    String res;
                    cont_DetalleDesembolso=0;
                    flag_OrdenPago=0; flag_Liquidacion=0; flag_Cronograma=0; flag_Anexo=0; flag_Cadena=0; cont_PrintAllxCliente=0;                  
                    float otrosDetalleDesembolso=0;
                    boolean flag_ModificacionDeFlags=false; //  indica si se mando a imprimir algun documento de los pendientes del cliente
                    int esSoloVentanilla = 0;
//                        Font arial_normal = new Font(Font.getFamily("ARIAL"), 9);
//                        Font arial_negrita = new Font(Font.getFamily("ARIAL"), 9, Font.BOLD);
                    for(int i=0; i<clientes.size(); i++) {
                        cliente = new wlIntegranteBean();
                        cliente = clientes.getwlIntegranteBean(i);  
                        cont_DetalleDesembolso=0;
                        otrosDetalleDesembolso=0;
                        flag_OrdenPago=cliente.getFlag_OrdenPago();
                        flag_Liquidacion=cliente.getFlag_Liquidacion();
                        flag_Cronograma=cliente.getFlag_Cronograma();
                        flag_Anexo=cliente.getFlag_Anexo();
                        flag_ModificacionDeFlags=false;
                        
                        // Obtenemos el mensaje generico que se va a mostrar al pie de la OP, CR y LI, AGRWLH, 30/08/2014
//                        System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 003");
                        msgLugarDePago = objDispatcher.Obtener_Mensaje_Generico(cliente.getEsXVentanillaObligatorio());
//                        System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 004  1:"+orden+"-2:"+flag_OrdenPago+"-3:"+cliente.getEsVentanilla());
                        
//                        esSoloVentanilla = objDispatcher.esSoloVentanilla(cliente.getUsuario(), cliente.getClienteDistrito());
                        System.out.println("-->esSoloVentanilla:"+cliente.getUbigeoCliente()+":"+cliente.getClienteDistrito());
                        //  EsVentanilla = 95 -> INDICA QUE ES TRANSFERENCIA, ENTONCES NO SE GENERA ORDEN DE PAGO.
                        if(orden!=null && orden.trim().equals("ok") && (flag_OrdenPago==0) && (cliente.getEsVentanilla() != 95) && (cliente.getEsVentanilla() != 13)) {
//                            System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 005");
                            flag_docsGeneradosXSolicitud++;
                            flag_OrdenPago=1;
                            flag_ModificacionDeFlags = true;
                            numero = new nat((int)(cliente.getMonto()/1));
                            decimales = cliente.getS_monto().trim().substring(cliente.getS_monto().indexOf(".")+1);
                            res = numero.convertirLetras((int)(cliente.getMonto()/1));
                            
                            msg = "Banco Agropecuario                              ORDEN DE PAGO EN "+cliente.getNomMoneda()+
                                    "                                N° Préstamo:  "+cliente.getNumPrestamo();
                            
                            Phrase myPhrase;
                            Phrase myPhrase1;
                            Phrase myPhrase2;
                            String res_aux = "";
                                    
                            if(cliente.getEsVentanilla() != 10)
                            {
//                                System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 006");
                                document.add(new Paragraph(" ", arial_normal));
                                document.add(new Paragraph(msg, arial_negrita));
                                document.add(new Paragraph("                                                                            Banco : "+cliente.getNumBanco(), arial_normal));

                                myPhrase = new Phrase("Nombre/Razon Soc. : ", arial_normal);
                                myPhrase.add(new Phrase(cliente.getNombCliente().trim(), arial_negrita));
                                document.add(myPhrase);
                                document.add(new Paragraph("Doc. Identidad ...... : "+cliente.getTipoDocumento().trim()+" "+cliente.getNumDocumento().trim()+
                                        "                                                                 MONTO NETO A COBRAR "+cliente.getMoneda()+"    "+cliente.getS_montoFormateado().trim().substring(0, cliente.getS_montoFormateado().trim().indexOf(".")+1)+decimales, arial_normal));
                                res_aux = res != null?res.toUpperCase():"-";
                                document.add(new Paragraph("En letras ...... : "+res_aux+" CON "+decimales+"/100", arial_normal));
                                document.add(new Paragraph(" ", arial_normal));
                                document.add(new Paragraph("FECHA PARA HACER EFECTIVO EL COBRO : "+cliente.getFechaDeCobro().trim(), arial_negrita));
    //                                document.add(new Paragraph("Banco ....................:   BANCO DE LA NACION", arial_normal));
    //                                document.add(new Paragraph("Oficina de Cobro .....:   "+cliente.getNomOficinaDeCobro(), arial_normal));
    //                                document.add(new Paragraph("Dirección ................:   "+cliente.getDirecOficinaDeCobro(), arial_normal));
                                document.add(new Paragraph(" ", arial_normal));
                                document.add(new Paragraph("                                                                                    DESEMBOLSO CONFORME : _________________________", arial_normal));
                                document.add(new Paragraph("                                                                                                                                                 Firma del Titular", arial_normal));
                                document.add(new Paragraph("Número de Control : "+cliente.getNumOrdenPago()+"                                                                                        Comprobante para :", arial_normal));
                                document.add(new Paragraph("Hecho por "+usuario.trim()+"   "+cliente.getFechaImpresionOP().trim()+" - "+cliente.getHoraImpresionOP().trim()+"                                                                     BANCO DE LA NACIÓN", arial_normal));
//                                document.add(new Paragraph(" ", arial_normal));
                                document.add(new Paragraph("   R.U.C.   20504565794", arial_normal));
                                document.add(new Paragraph(" ", arial_normal));
                                // Modificado x WLH, cambiar el mensaje, dependiendo si se tiene ventanilla o no, 23/11/2013
//                                if(objUsuario.getTieneCajero().equals("V"))
//                                    document.add(new Paragraph("Amigo productor, Ud. tiene 30 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. Para hacer efectivo el cobro y hacer sus pagos, puede acercarse a las ventanillas de nuestra "+ objUsuario.getNomAgencia() +" de lunes a viernes en horario corrido de 9 am. a 6 pm. y sábados de 9 am. a 1 pm.", arial_negrita));
//                                else
//                                    document.add(new Paragraph("Amigo productor, Ud. tiene 30 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. Para hacer efectivo el cobro, puede acercarse a cualquier oficina del Banco de la Nación a nivel nacional.", arial_negrita));                            
                                 // Comentado x WLH, se cambiará el mensaje, dependiendo si ubigeo del cliente se encuentra registrado en tabla AGTAB '70', donde se encuentra
                                 // la relación de distritos que son atendidos exclusivamente por nuestras ventanillas, 30/08/2014 (Requerimiento de Juan Espinoza, Luisa Baca y Stephanie Vucetich)
//                                 document.add(new Paragraph("Amigo productor, Ud. tiene 15 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. " + msgLugarDePago, arial_negrita));
                                
                                // Cambio de mensaje, se esta unificando el mensaje para los creditos que salen por ventanilla, requerido por Carlos Ginoccio, mail de Yossy Garcia, 04/12/2015
                                if(cliente.getEsVentanilla()==10)   //  Es ventanilla
                                {
                                    myPhrase1 = new Phrase("CENTRO DE COBRO DE ÓRDENES DE PAGO: ", arial_negrita );
                                    myPhrase1.add(new Phrase("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
                                    document.add(myPhrase1);
                                    
                                    myPhrase2 = new Phrase("CENTROS DE PAGOS DE CUOTAS: ", arial_negrita );
                                    myPhrase2.add(new Phrase("AGROBANCO, BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
                                    document.add(myPhrase2);
                                    
//                                    document.add(new Paragraph("Amigo Productor: Para tu comodidad ahora puedes pagar tus cuotas en las oficinas de: BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC. ", arial_negrita));
//                                    document.add(new Paragraph("Recuerda: Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO. ", arial_negrita));
                                }
                                else
                                {
                                    document.add(new Paragraph(msgLugarDePago, arial_negrita));
                                }
                                
                                if(cliente.getIAnhoDesembolso()>2015)
                                {
                                    document.add(new Paragraph("Si tienes más de un préstamo y realizas tu pago en el BN, indica el NÚMERO de DNI y de PRÉSTAMO, que deseas pagar, el mismo que lo ubicas en tu orden o cronograma de pagos.", arial_negrita_8));
                                    document.add(new Paragraph("IMPORTANTE: Ud. tiene 15 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. ", arial_negrita_8));
                                }                                    
                                else
                                    document.add(new Paragraph("IMPORTANTE: Ud. tiene 30 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. ", arial_negrita));
                                
                                
//                                System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 007");
                            }
                            
//                            System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 008");
                            
//                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph(msg, arial_negrita));
                            document.add(new Paragraph("                                                                            Banco : "+cliente.getNumBanco(), arial_normal));
                            myPhrase = new Phrase("Nombre/Razon Soc. : ", arial_normal);
                            myPhrase.add(new Phrase(cliente.getNombCliente().trim(), arial_negrita));
                            document.add(myPhrase);
                            document.add(new Paragraph("Doc. Identidad ...... : "+cliente.getTipoDocumento().trim()+" "+cliente.getNumDocumento().trim()+
                                    "                                                                 MONTO NETO A COBRAR "+cliente.getMoneda()+"      "+cliente.getS_montoFormateado().trim().substring(0, cliente.getS_montoFormateado().trim().indexOf(".")+1)+decimales, arial_normal));
                            res_aux = res != null?res.toUpperCase():"-";
                            document.add(new Paragraph("En letras ...... : "+res_aux+" CON "+decimales+"/100", arial_normal));
                            document.add(new Paragraph(" ", arial_negrita));
                            document.add(new Paragraph("FECHA PARA HACER EFECTIVO EL COBRO : "+cliente.getFechaDeCobro().trim()+"                                           Clave Seguridad : "+cliente.getSClave(), arial_negrita));
//                                document.add(new Paragraph("Banco ....................:   BANCO DE LA NACION", arial_normal));
//                                document.add(new Paragraph("Oficina de Cobro .....:   "+cliente.getNomOficinaDeCobro(), arial_normal));
//                                document.add(new Paragraph("Dirección ................:   "+cliente.getDirecOficinaDeCobro(), arial_normal));
                            document.add(new Paragraph(" ", arial_negrita));
                            document.add(new Paragraph("Número de Control : "+cliente.getNumOrdenPago()+"                                                                                           Comprobante para :", arial_normal));
                            document.add(new Paragraph("Hecho por "+usuario.trim()+"   "+cliente.getFechaImpresionOP().trim()+" - "+cliente.getHoraImpresionOP().trim()+"                                                                                   CLIENTE", arial_normal));
//                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph("   R.U.C.   20504565794", arial_normal));
                            document.add(new Paragraph(" ", arial_negrita));
                            
                            
                            // Cambio de mensaje, se esta unificando el mensaje para los creditos que salen por ventanilla, requerido por Carlos Ginoccio, mail de Yossy Garcia, 04/12/2015
                                if(cliente.getEsVentanilla()==10)
                                {
//                                    ver 1.0
//                                    document.add(new Paragraph("Amigo Productor: Para tu comodidad ahora puedes pagar tus cuotas en las oficinas de: BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC. ", arial_negrita));
//                                    document.add(new Paragraph("Recuerda: Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO. ", arial_negrita));
//                                    ver 2.0
//                                    myPhrase1 = new Phrase("CENTRO DE COBRO DE ORDENES DE PAGO: ", arial_negrita );
//                                    myPhrase1.add(new Phrase("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
//                                    document.add(myPhrase1);
//                                    document.add(new Paragraph(" ", arial_normal));
//                                    myPhrase2 = new Phrase("CENTROS DE PAGOS DE CUOTAS: ", arial_negrita );
//                                    myPhrase2.add(new Phrase("AGROBANCO, BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
//                                    document.add(myPhrase2);
//                                    ver 3.0
                                    document.add(new Paragraph("¿DÓNDE PUEDO COBRAR ESTA ORDEN DE PAGO?", arial_negrita));
                                    document.add(new Paragraph("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
                                    document.add(new Paragraph("¿DÓNDE PUEDO PAGAR LAS CUOTAS DE MI CRÉDITO?", arial_negrita));
                                    document.add(new Paragraph("Puedes pagar tus cuotas en CUALQUIER VENTANILLA de AGROBANCO, Banco de Crédito del Perú (BCP), Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
                                    
                                }
                                else
                                {
                                    document.add(new Paragraph(msgLugarDePago, arial_negrita));
                                }                                                            
                            
//                            System.out.println("-->ORDEN DE PAGO: wlGeneraPrintServlet-->A 010");
                            
                            if(cliente.getIAnhoDesembolso()>2015)
                            {
                                document.add(new Paragraph("Si tienes más de un préstamo y realizas tu pago en el BN, indica el NÚMERO de DNI y de PRÉSTAMO, que deseas pagar, el mismo que lo ubicas en tu orden o cronograma de pagos.", arial_negrita_8));
                                document.add(new Paragraph("IMPORTANTE: Ud. tiene 15 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. ", arial_negrita_8));
                            }  
                            else
                                document.add(new Paragraph("IMPORTANTE: Ud. tiene 30 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. ", arial_negrita));


                                                            
//                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph(msg, arial_negrita));
                            document.add(new Paragraph("                                                                            Banco : "+cliente.getNumBanco(), arial_normal));
                            myPhrase = new Phrase("Nombre/Razon Soc. : ", arial_normal);
                            myPhrase.add(new Phrase(cliente.getNombCliente().trim(), arial_negrita));
                            document.add(myPhrase);
                            document.add(new Paragraph("Doc. Identidad ...... : "+cliente.getTipoDocumento().trim()+" "+cliente.getNumDocumento().trim()+
                                    "                                                                 MONTO NETO A COBRAR "+cliente.getMoneda()+"      "+cliente.getS_montoFormateado().trim().substring(0, cliente.getS_montoFormateado().trim().indexOf(".")+1)+decimales, arial_normal));
                            res_aux = res != null?res.toUpperCase():"-";
                            document.add(new Paragraph("En letras ...... : "+res_aux+" CON "+decimales+"/100", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph("FECHA PARA HACER EFECTIVO EL COBRO : "+cliente.getFechaDeCobro().trim(), arial_negrita));
//                                document.add(new Paragraph("Banco ....................:   BANCO DE LA NACION", arial_normal));
//                                document.add(new Paragraph("Oficina de Cobro .....:   "+cliente.getNomOficinaDeCobro(), arial_normal));
//                                document.add(new Paragraph("Dirección ................:   "+cliente.getDirecOficinaDeCobro(), arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph("                                                                                    RECIBI O.P. CONFORME : ___________________________", arial_negrita));
                            document.add(new Paragraph("                                                                                                                                              Firma del Titular", arial_normal));
                            document.add(new Paragraph("Número de Control : "+cliente.getNumOrdenPago()+"                                                                                    Comprobante para :", arial_normal));
                            document.add(new Paragraph("Hecho por "+usuario.trim()+"   "+cliente.getFechaImpresionOP().trim()+" - "+cliente.getHoraImpresionOP().trim()+"                                                                         AGROBANCO", arial_normal));
//                            document.add(new Paragraph(" ", arial_negrita));
                            document.add(new Paragraph("   R.U.C.   20504565794", arial_normal));
                            document.add(new Paragraph(" ", arial_negrita));
                            
                            
                            // Cambio de mensaje, se esta unificando el mensaje para los creditos que salen por ventanilla, requerido por Carlos Ginoccio, mail de Yossy Garcia, 04/12/2015
                                if(cliente.getEsVentanilla()==10)
                                {
//                                    document.add(new Paragraph("Amigo Productor: Para tu comodidad ahora puedes pagar tus cuotas en las oficinas de: BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC. ", arial_negrita));
//                                    document.add(new Paragraph("Recuerda: Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO. ", arial_negrita));
//                                    myPhrase1 = new Phrase("CENTRO DE COBRO DE ORDENES DE PAGO: ", arial_negrita );
//                                    myPhrase1.add(new Phrase("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
//                                    document.add(myPhrase1);
//                                    document.add(new Paragraph(" ", arial_normal));
//                                    myPhrase2 = new Phrase("CENTROS DE PAGOS DE CUOTAS: ", arial_negrita );
//                                    myPhrase2.add(new Phrase("AGROBANCO, BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
//                                    document.add(myPhrase2);
//                                      ver 3.0
                                    document.add(new Paragraph("¿DÓNDE PUEDO COBRAR ESTA ORDEN DE PAGO?", arial_negrita));
                                    document.add(new Paragraph("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
                                    document.add(new Paragraph("¿DÓNDE PUEDO PAGAR LAS CUOTAS DE MI CRÉDITO?", arial_negrita));
                                    document.add(new Paragraph("Puedes pagar tus cuotas en CUALQUIER VENTANILLA de AGROBANCO, Banco de Crédito del Perú (BCP), Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
                                                                      
                                }
                                else
                                {
                                    document.add(new Paragraph(msgLugarDePago, arial_negrita));
                                }                                                            
                            
                            if(cliente.getIAnhoDesembolso()>2015)
                            {
                                document.add(new Paragraph("Si tienes más de un préstamo y realizas tu pago en el BN, indica el NÚMERO de DNI y de PRÉSTAMO, que deseas pagar, el mismo que lo ubicas en tu orden o cronograma de pagos.", arial_negrita_8));
                                document.add(new Paragraph("IMPORTANTE: Ud. tiene 15 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. ", arial_negrita_8));
                            }  
                            else
                                document.add(new Paragraph("IMPORTANTE: Ud. tiene 30 días calendario para hacer efectivo su desembolso; de no hacerlo, este crédito será anulado. ", arial_negrita));
                            
                            
                            document.newPage();
                        }   // if
                        
                        
                        //  ------------------------------------------------------ Liquidacion --------------------------------------------
                     
                        if(liquidacion!=null && liquidacion.trim().equals("ok") && (flag_Liquidacion==0) && (cliente.getEsVentanilla() != 10)) 
                        {
                            Phrase myPhrase;
                            Phrase myPhrase1;
                            Phrase myPhrase2;
                            //  Si esVentanilla = 10. => no se genera Liquidación xq es reemplazado x el voucher
                            flag_docsGeneradosXSolicitud++;
                            flag_Liquidacion=1;
                            flag_ModificacionDeFlags = true;
                            document.add(new Paragraph("                                                                          LIQUIDACION DE DESEMBOLSO ", arial_negrita));
                            document.add(new Paragraph("                                                                                 PRÉSTAMO EN  "+cliente.getNomMoneda(), arial_negrita));
                            document.add(new Paragraph("Nombre .........................: "+cliente.getNombCliente(), arial_normal));
                            document.add(new Paragraph("Doc. Identidad ...............: "+cliente.getTipoDocumento().trim()+" "+cliente.getNumDocumento().trim(), arial_normal));
                            document.add(new Paragraph("Dirección .......................: "+cliente.getDirecCliente(), arial_normal));
                            document.add(new Paragraph("Compañia de Seguros ..: "+cliente.getCompAseguradora(), arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            
                            PdfPTable table = new PdfPTable(5);
                            
                            PdfPCell celda1 = new PdfPCell(new Paragraph(" Préstamo N°. "+cliente.getTipoMoneda()+" - "+cliente.getNumPrestamo(), arial_normal));
                            celda1.setColspan(3);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Fecha Desembolso .... : "+cliente.getFechaDeCobro(), arial_normal));                            
//                            celda1 = new PdfPCell(new Paragraph(" Fecha Desembolso .... : 09/03/2020", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            
                            celda1 = new PdfPCell(new Paragraph(" Monto Desembolso  ( "+cliente.getMoneda()+" ) :", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(cliente.getS_montoDesembolsoFormateado()+"   ", arial_normal));
                            celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Fecha Vencimiento ... : "+cliente.getFechaVencimiento(), arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            
                            celda1 = new PdfPCell(new Paragraph("", arial_normal));
                            celda1.setColspan(3);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Int. Compensatorio .... : "+cliente.getTasaIntCompenFormateado()+" % TEA", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            
                            celda1 = new PdfPCell(new Paragraph("", arial_normal));
                            celda1.setColspan(3);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Tasa Int. Mora ........... : "+cliente.getTasaIntMoratFormateado()+" % TEA", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            
                            int cont_blancos = 30;
                            String cad_blancos ="";
                            for(int j=0; j<cliente.getDetalleDesembolsoVector().size(); j++) {
                                // if(cont_DetalleDesembolso<4)
                                if(cont_DetalleDesembolso<6)
                                    
                                {
                                    cont_blancos = cont_blancos - cliente.getDetalleDesembolsoVector().getwlDetalleDesembolsoBean(j).getConcepto().trim().length();
                                    for(int y = 0; y < cont_blancos; y++ ) {
                                        cad_blancos = cad_blancos + "_";
                                    }
                                    
//                                        celda1 = new PdfPCell(new Paragraph(cliente.getDetalleDesembolsoVector().getwlDetalleDesembolsoBean(j).getConcepto().trim().toUpperCase()+" "+cad_blancos+" : "+cliente.getMoneda(), arial_normal));
                                    celda1 = new PdfPCell(new Paragraph(cliente.getDetalleDesembolsoVector().getwlDetalleDesembolsoBean(j).getConcepto().trim().toUpperCase()+"   ( "+cliente.getMoneda()+" ) :", arial_normal));
                                    celda1.setColspan(2);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph(cliente.getDetalleDesembolsoVector().getwlDetalleDesembolsoBean(j).getMontoFormateado()+"   ", arial_normal));
                                    celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph(" ", arial_normal));
                                    celda1.setColspan(2);
                                    table.addCell(celda1);
                                } else {
                                    otrosDetalleDesembolso = otrosDetalleDesembolso + cliente.getDetalleDesembolsoVector().getwlDetalleDesembolsoBean(j).getMonto();
                                }
                                cont_DetalleDesembolso++;
                                cont_blancos = 30;
                                cad_blancos ="";
                            }
                            //if(cliente.getDetalleDesembolsoVector().size()<4)
                            if(cliente.getDetalleDesembolsoVector().size()<5) {
                                //for(int k=cliente.getDetalleDesembolsoVector().size(); k<4; k++)
                                for(int k=cliente.getDetalleDesembolsoVector().size(); k<5; k++) {
                                    celda1 = new PdfPCell(new Paragraph(" ", arial_normal));
                                    celda1.setColspan(2);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph(" ", arial_normal));
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph(" ", arial_normal));
                                    celda1.setColspan(2);
                                    table.addCell(celda1);
                                    
                                    
                                }
                            }
                            
                            celda1 = new PdfPCell(new Paragraph(" Otros   ( "+cliente.getMoneda()+" ) :", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(formateador.format((double)(otrosDetalleDesembolso))+"   ", arial_normal));
                            celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Capital Adeudado ( "+cliente.getMoneda()+" ) : "+cliente.getCapitalAdeudado(), arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            
                            celda1 = new PdfPCell(new Paragraph("Neto Recibido en Efectivo   ( "+cliente.getMoneda()+" ) :", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
//                            celda1 = new PdfPCell(new Paragraph(cliente.getNetoRecibidoCalculadoFormateado().trim().substring(0, cliente.getNetoRecibidoCalculadoFormateado().trim().indexOf(".")+1)+decimales+"   ", arial_normal));
                            celda1 = new PdfPCell(new Paragraph(cliente.getNetoRecibidoCalculadoFormateado().trim()+"   ", arial_normal));
                            celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" ", arial_normal));
                            celda1.setColspan(2);
                            table.addCell(celda1);
                            
                            document.add(table);
                            
                            document.add(new Paragraph("Hecho por  _______________________________________ ", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph("   R.U.C.   20504565794                                        "+UtilFunciones.HoraActual()+"   -   "+UtilFunciones.FechaActual()+"                                             CLIENTE", arial_normal));
//                            document.add(new Paragraph("   R.U.C.   20504565794                                        "+UtilFunciones.HoraActual()+"   -   09/03/2020                                             CLIENTE", arial_normal));
                            
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph("                                                                          LIQUIDACION DE DESEMBOLSO ", arial_negrita));
                            document.add(new Paragraph("                                                                                 PRÉSTAMO EN  "+cliente.getNomMoneda(), arial_negrita));
                            document.add(new Paragraph("Nombre .........................: "+cliente.getNombCliente(), arial_normal));
                            document.add(new Paragraph("Doc. Identidad ...............: "+cliente.getTipoDocumento().trim()+" "+cliente.getNumDocumento().trim(), arial_normal));
                            document.add(new Paragraph("Dirección .......................: "+cliente.getDirecCliente(), arial_normal));
                            document.add(new Paragraph("Compañia de Seguros ..: "+cliente.getCompAseguradora(), arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            
                            document.add(table);
                            
                            document.add(new Paragraph("Hecho por _______________________________________", arial_normal));
                            document.add(new Paragraph(" ", arial_normal));
                            document.add(new Paragraph("   R.U.C.   20504565794                                        "+UtilFunciones.HoraActual()+"   -   "+UtilFunciones.FechaActual()+"                                             BANCO", arial_normal));
//                            document.add(new Paragraph("   R.U.C.   20504565794                                        "+UtilFunciones.HoraActual()+"   -   09/03/2020                                             BANCO", arial_normal));                                                                                                              
                            
                            document.add(new Paragraph(" ", arial_normal));
                            
                            // Comentado x WLH, se cambiará el mensaje, dependiendo si ubigeo del cliente se encuentra registrado en tabla AGTAB '70', donde se encuentra
                            // la relación de distritos que son atendidos exclusivamente por nuestras ventanillas, 30/08/2014 (Requerimiento de Juan Espinoza, Luisa Baca y Stephanie Vucetich)
//                            document.add(new Paragraph( msgLugarDePago, arial_normal));
                            
                            // Cambio de mensaje, se esta unificando el mensaje para los creditos que salen por ventanilla, requerido por Carlos Ginoccio, mail de Yossy Garcia, 04/12/2015
                                if(cliente.getEsVentanilla()==10)
                                {
//                                    document.add(new Paragraph("Amigo Productor: Para tu comodidad ahora puedes pagar tus cuotas en las oficinas de: BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC. ", arial_negrita));
//                                    document.add(new Paragraph("Recuerda: Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO. ", arial_negrita));
                                
//                                    myPhrase1 = new Phrase("CENTRO DE COBRO DE ORDENES DE PAGO: ", arial_negrita );
//                                    myPhrase1.add(new Phrase("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
//                                    document.add(myPhrase1);
//                                    document.add(new Paragraph(" ", arial_normal));
//                                    myPhrase2 = new Phrase("CENTROS DE PAGOS DE CUOTAS: ", arial_negrita );
//                                    myPhrase2.add(new Phrase("AGROBANCO, BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
//                                    document.add(myPhrase2);
                                //                                      ver 3.0
                                    document.add(new Paragraph("CENTRO DE COBRO DE ÓRDENES DE PAGO:", arial_negrita));
                                    document.add(new Paragraph("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
                                    document.add(new Paragraph("¿DÓNDE PUEDO PAGAR LAS CUOTAS DE MI CRÉDITO?", arial_negrita));
                                    document.add(new Paragraph("Puedes pagar tus cuotas en CUALQUIER VENTANILLA de AGROBANCO, Banco de Crédito del Perú (BCP), Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
                                      

                                }
                                else
                                {
                                    document.add(new Paragraph(msgLugarDePago, arial_negrita));
                                    document.add(new Paragraph("Si tienes más de un préstamo y realizas tu pago en el BN, indica el NÚMERO de DNI y de PRÉSTAMO, que deseas pagar, el mismo que lo ubicas en tu orden o cronograma de pagos.", arial_negrita_8));
                                }
                            
                            document.newPage();
                            //                            document.add(new Paragraph(" ", arial_negrita));  X 23
                            
                        }

                        //********************************  Cronograma  ************************************
                        
                        if(cronograma!=null && cronograma.trim().equals("ok") && (flag_Cronograma==0)) {
//                            System.out.println("==========>>>>>>"+cliente.getCuotas().size()+"*");
                            Phrase myPhrase;
                            Phrase myPhrase1;
                            Phrase myPhrase2;
                            if(cliente.getCuotas()!=null && cliente.getCuotas().size()>0) {
                                flag_docsGeneradosXSolicitud++;
                                flag_Cronograma=1;
                                flag_ModificacionDeFlags = true;
                                document.add(new Paragraph("                                               HOJA RESUMEN - CONTRATO DE LÍNEA DE CREDITO (PARTE III)", arial_negrita));
                                document.add(new Paragraph("  ", arial_normal_8));
                                document.add(new Paragraph("                          BANCO AGROPECUARIO - AGROBANCO                     Fecha :  "+UtilFunciones.FechaActual(), arial_normal_11));
//                                document.add(new Paragraph("                          BANCO AGROPECUARIO - AGROBANCO                     Fecha :  09/03/2020", arial_normal_11));                              
                                                                                             
                                document.add(new Paragraph(" ", arial_normal_11));
                                document.add(new Paragraph("          CRONOGRAMA DE PAGOS ", arial_normal_11));
                                document.add(new Paragraph(" ", arial_normal_11));
                                
                                PdfPTable cabeceraPrincipal = new PdfPTable(6);
                                cabeceraPrincipal.setWidthPercentage(100);
                                cabeceraPrincipal.getDefaultCell().setBorderWidth(0);
                                PdfPCell celda1 = new PdfPCell(new Paragraph("    Cliente ................................ :      "+cliente.getCodCliente()+"     "+cliente.getNombCliente(), arial_normal_11));
                                celda1.setColspan(6);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                
                                
                                celda1 = new PdfPCell(new Paragraph("    Numero préstamo .............. :" , arial_normal_11));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(cliente.getNumPrestamo()+"   ", arial_normal_11));
                                celda1.setBorderWidth(0);
                                celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(" " , arial_normal_11));
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("Fecha Desembolso : "+cliente.getFechaDeCobro(), arial_normal_11));
//                                celda1 = new PdfPCell(new Paragraph("Fecha Desembolso : 09/03/2020", arial_normal_11));                                                                                                                                                              
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);                                                                                           
                                
                                celda1 = new PdfPCell(new Paragraph("    Tasa Interes Compensatorio :" , arial_normal_11));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(cliente.getTasaIntCompenFormateado()+" %  TEA ", arial_normal_11));
                                celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(" " , arial_normal_11));
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("Moneda : "+cliente.getNomMoneda() + "    N° Cuotas : "+cliente.getNumCuotas(), arial_normal_10));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                
                                celda1 = new PdfPCell(new Paragraph("    Tasa Interes Moratorio ....... :" , arial_normal_11));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(cliente.getTasaIntMoratFormateado()+" %  TEA ", arial_normal_11));
                                celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(" " , arial_normal_11));
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
//                                    if(cliente.getNumPeriodicidad()==0)
//                                        celda1 = new PdfPCell(new Paragraph("Periodicidad : "+cliente.getTerminoPeriodicidad() , arial_normal_10));
//                                    else
//                                        celda1 = new PdfPCell(new Paragraph("Periodicidad : "+cliente.getNumPeriodicidad()+"  "+cliente.getTerminoPeriodicidad() , arial_normal_11));
                                if (cliente.getCuotas().size()>2)
                                    celda1 = new PdfPCell(new Paragraph("Forma Pago : CUOTAS", arial_normal_10));
                                else
                                    if (cliente.getCuotas().size()==2)
                                        celda1 = new PdfPCell(new Paragraph("Forma Pago : VENCIMIENTO", arial_normal_10));
                                
//                                celda1 = new PdfPCell(new Paragraph(" " , arial_normal_11));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                
                                celda1 = new PdfPCell(new Paragraph("    Comision ............................ :" , arial_normal_11));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(cliente.getTasaComisionDesembolso()+" %         ", arial_normal_11));
                                celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);                                
                                
                                celda1 = new PdfPCell(new Paragraph(" " , arial_normal_11));
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("Monto préstamo : "+cliente.getMoneda()+  "  "+cliente.getS_montoDesembolsoFormateado(), arial_normal_10));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                                                                                                                
                                celda1 = new PdfPCell(new Paragraph("    Tasa Costo Efectivo Anual . :" , arial_normal_11));
                                celda1.setColspan(2);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(cliente.getTasaCostEfectAnualFormateado()+" %  TCEA ", arial_normal_10));
                                celda1.setHorizontalAlignment(Element.ALIGN_RIGHT);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph(" " , arial_normal_11));
                                celda1.setColspan(3);
                                celda1.setBorderWidth(0);
                                cabeceraPrincipal.addCell(celda1);
                                
                                document.add(cabeceraPrincipal);
                                
                                if(cliente.getNumBanco()!= null && cliente.getNumBanco().trim().length()>0)
                                {
                                    if(cliente.getNumBanco().trim().equals("12"))
                                    {
                                        document.add(new Paragraph(" ", arial_normal_11)); 
                                        document.add(new Paragraph(" CRÉDITO FONDO AGROPERÚ", arial_negrita_11)); 
                                    }
                                }
                                
                                
                                document.add(new Paragraph(" ", arial_normal_11));                              
                                
                                PdfPTable datatable = new PdfPTable(9);
                                int headerwidths[] = { 9, 16, 14, 12, 9, 9, 9, 14, 8 }; // percentage
                                datatable.setWidths(headerwidths);
                                datatable.setWidthPercentage(100); // percentage
                                datatable.getDefaultCell().setPadding(3);
                                datatable.getDefaultCell().setBorderWidth(2);
                                datatable.getDefaultCell().setHorizontalAlignment(Element.ALIGN_CENTER);
                                datatable.addCell(new Paragraph("N° Cuota", arial_negrita));
                                datatable.addCell(new Paragraph("Fecha de Pago", arial_negrita));
                                datatable.addCell(new Paragraph("Capital", arial_negrita));
                                datatable.addCell(new Paragraph("Interes", arial_negrita));
                                datatable.addCell(new Paragraph("Mora", arial_negrita));
                                datatable.addCell(new Paragraph("ITF", arial_negrita));
//                                    datatable.addCell(new Paragraph("Otros", arial_negrita_11));
                                datatable.addCell(new Paragraph("Portes", arial_negrita));
                                datatable.addCell(new Paragraph("Monto Cuota", arial_negrita));
                                datatable.addCell(new Paragraph("Period (dias)", arial_negrita));
                                
                                datatable.setHeaderRows(1); // this is the end of the table header
                                datatable.getDefaultCell().setBorderWidth(1);
                                for (int p = 0; p < cliente.getCuotas().size(); p++) {
                                    if (p % 2 == 1) {
                                        datatable.getDefaultCell().setGrayFill(0.9f);
                                    }
                                    if(cliente.getCuotas().getwlCuotasBean(p).getNumCuota()==0) {
                                        datatable.addCell(new Paragraph(" ", arial_normal));
                                        datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getFechaVencimiento(), arial_negrita));
                                    } else {
                                        datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getNumCuota()+"", arial_normal));
                                        datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getFechaVencimiento(), arial_normal));
                                    }
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getCapital(), arial_normal));
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getInteres(), arial_normal));
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getMora(), arial_normal));
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getItf(), arial_normal));
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getOtros(), arial_normal));
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getMontoCuota(), arial_normal));
                                    datatable.addCell(new Paragraph(cliente.getCuotas().getwlCuotasBean(p).getPeriodicidad()+"", arial_normal));
                                    
                                    if (p % 2 == 1) {
                                        datatable.getDefaultCell().setGrayFill(1);
                                    }
                                }
                                document.add(datatable);
                                document.add(new Paragraph(" "));
//                                String mensaje = objDispatcher.Obtener_Mensaje_Cronograma();  //  remplazado por Obtener_Mensaje_Generico, AGRWLH, 30/08/2014
//                                document.add(new Paragraph(mensaje, arial_negrita));
                                // Comentado x WLH, se cambiará el mensaje, dependiendo si ubigeo del cliente se encuentra registrado en tabla AGTAB '70', donde se encuentra
                                // la relación de distritos que son atendidos exclusivamente por nuestras ventanillas, 30/08/2014 (Requerimiento de Juan Espinoza, Luisa Baca y Stephanie Vucetich)
//                                document.add(new Paragraph( msgLugarDePago, arial_normal));
                                
                                // Cambio de mensaje, se esta unificando el mensaje para los creditos que salen por ventanilla, requerido por Carlos Ginoccio, mail de Yossy Garcia, 04/12/2015
                                if(cliente.getEsVentanilla()==10)
                                {
//                                    document.add(new Paragraph("Amigo Productor: Para tu comodidad ahora puedes pagar tus cuotas en las oficinas de: BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC. ", arial_negrita));
//                                    document.add(new Paragraph("Recuerda: Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO. ", arial_negrita));
                                    
//                                    myPhrase1 = new Phrase("CENTRO DE COBRO DE ORDENES DE PAGO: ", arial_negrita );
//                                    myPhrase1.add(new Phrase("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
//                                    document.add(myPhrase1);
//                                    document.add(new Paragraph(" ", arial_normal));
//                                    myPhrase2 = new Phrase("CENTROS DE PAGOS DE CUOTAS: ", arial_negrita );
//                                    myPhrase2.add(new Phrase("AGROBANCO, BCP, Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
//                                    document.add(myPhrase2);                                    
                                    //                                      ver 3.0
                                    document.add(new Paragraph("CENTRO DE COBRO DE ÓRDENES DE PAGO:", arial_negrita));
                                    document.add(new Paragraph("Tus Órdenes de Pago sólo puedes cobrarlas en las VENTANILLAS DE AGROBANCO.", arial_normal));
                                    document.add(new Paragraph("¿DÓNDE PUEDO PAGAR LAS CUOTAS DE MI CRÉDITO?", arial_negrita));
                                    document.add(new Paragraph("Puedes pagar tus cuotas en CUALQUIER VENTANILLA de AGROBANCO, Banco de Crédito del Perú (BCP), Interbank y Banco de La Nación. Sólo acércate a estos centros de pago con el número de tu DNI o RUC.", arial_normal));
                                      
                                }
                                else
                                {
                                    document.add(new Paragraph(msgLugarDePago, arial_negrita));
                                }
                                
                                document.add(new Paragraph("Si tiene más de un préstamo y realiza su pago en el BANCO DE LA NACIÓN, podrás indicar el número del DNI y el número de CRÉDITO que desea pagar. El número de crédito está en la orden de pago o en el cronograma de pagos.", arial_negrita_8));
                                document.add(new Paragraph("Los pagos deben realizarse solo en los Bancos indicados, BAJO NINGUNA CIRCUNSTANCIA ENTREGUES DINERO A NUESTROS COLABORADORES O A TERCERAS PERSONAS.", arial_negrita));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph("El cronograma no incluye los gastos que pudieran haber sido pagados por EL CLIENTE directamente.", arial_normal));
                                document.add(new Paragraph("El cronograma está sujeto a modificación conforme se desarrolle  el ciclo productivo y se ejecuten los desembolsos, previa supervisión, indicados en el plan de desembolso.", arial_normal));
                                document.add(new Paragraph("El cronograma de pagos que se emita inicialmente por cada desembolsado otorgado con cargo al crédito, tendrán el carácter de preliminar, y serán reemplazados por los documentos finales luego de realizado el desembolso de el o los préstamos.", arial_normal));
                                document.add(new Paragraph("El cronograma de pagos definitivo, debidamente firmado por las partes, será parte integrante del Contrato de Línea de Crédito.", arial_normal));
                                
                                
                                //Modificación 15/04/2020 por requerimiento de CArgote para implementación de FIFPPA
                                /*
                                document.add(new Paragraph("Si tienes más de un préstamo y realizas tu pago en el BN, indica el NÚMERO de DNI y de PRÉSTAMO, que deseas pagar, el mismo que lo ubicas en tu orden o cronograma de pagos.", arial_negrita_8));
                                document.add(new Paragraph("Estos son los únicos canales de pago. En tal sentido no se debe otorgar dinero alguno al Gestor de Negocios.", arial_negrita));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph("El cronograma no incluye los gastos que pudieran haber sido pagados por EL CLIENTE directamente.", arial_normal));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph("El cronograma está sujeto a modificación conforme se vaya desarrollando el ciclo productivo y se ejecuten los " +
                                        "desembolsos supervisados indicados en el plan de desembolso.", arial_normal));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph("Este documento forma parte integrante del contrato suscrito entre EL BANCO y EL CLIENTE.", arial_normal));  
                                */
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph(" "));
                                document.add(new Paragraph("                                                     EL CLIENTE                                          EL BANCO", arial_negrita));  
                                document.add(new Paragraph(" "));
//                                document.add(new Paragraph("                                                     EL CLIENTE                                          EL CLIENTE (cónyuge)", arial_negrita));  // AGRWLH 09/10/2017. Se retiró al conyuge como firmante, requerido por NReyes 
//                                document.add(new Paragraph("                                                                                      EL BANCO", arial_negrita));

                                document.newPage();
                            }
                            
                        }

                        //********************************  Anexo A  ************************************
                        /*<INI:R0001>: MPALACIN 23/08/2013 */
                        if(anexo!=null && anexo.trim().equals("ok") && i_desembolso==1 && (flag_Anexo==0)) {
                            
                            flag_docsGeneradosXSolicitud++;
                            flag_Anexo=1;
                            flag_ModificacionDeFlags = true;
                            
                            
                            /******* TITULO *******/
                            //document.add(new Paragraph(" BANCO AGROPECUARIO - AGROBANCO", arial_negrita));
                            document.add(new Paragraph("                                               HOJA RESUMEN - CONTRATO DE LÍNEA DE CREDITO (PARTE II)", arial_negrita));
                            document.add(new Paragraph("  ", arial_normal_8));
                            document.add(new Paragraph("       V. INFORMACIÓN DEL CLIENTE:", arial_negrita));
                            document.add(new Paragraph("  ", arial_normal_8));
                            
                            /* TABLA PERSONA NATURAL */
                            document.add(new Paragraph(" PERSONA NATURAL", arial_negrita));
                            document.add(new Paragraph("  ", arial_normal_3));
                            PdfPTable table = new PdfPTable(12);
                            table.setWidthPercentage(100);
                            
                            PdfPCell celda1 = new PdfPCell();
                                    
                            if(cliente.getTipoDocumento().trim().equalsIgnoreCase("DNI"))
                            {
                                // Fila PERSONANATURAL - 1
                                celda1 = new PdfPCell(new Paragraph("     Nombre(s) Completos: " + cliente.getNom2Cliente(), arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 2
                                celda1 = new PdfPCell(new Paragraph("     Apellido Paterno: " + cliente.getApePatCliente(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Apellido Materno: " + cliente.getApeMatCliente(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 3
                                celda1 = new PdfPCell(new Paragraph("     Tipo Documento de Identidad (DNI)(CE): "+ cliente.getTipoDocumento(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("    Número : " + cliente.getNumDocumento(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                
                                // Fila PERSONANATURAL - 4
                                celda1 = new PdfPCell(new Paragraph("     Del cónyuge o conviviente: ", arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 5
                                celda1 = new PdfPCell(new Paragraph("     Nombre(s) completos : "  + cliente.getNombConyuge(), arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 6
                                celda1 = new PdfPCell(new Paragraph("     Apellido Paterno: " , arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Apellido Materno: ", arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 7
                                celda1 = new PdfPCell(new Paragraph("     Tipo Documento de Identidad (DNI)(CE): "+cliente.getTipoDocumentoCony(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("    Número: "+cliente.getNumDocumentoCony(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 8
                                celda1 = new PdfPCell(new Paragraph("     Dirección / Domicilio: " + cliente.getDirecCliente(), arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 9
                                celda1 = new PdfPCell(new Paragraph("     Departamento: "+cliente.getClienteDepartamento(), arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Provincia: "+cliente.getClienteProvincia(), arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Distrito : "+cliente.getClienteDistrito(), arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);

                                // Fila PERSONANATURAL - 10
                                celda1 = new PdfPCell(new Paragraph("     Referencia : " + cliente.getReferCliente(), arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);
                            }
                            else
                                if(cliente.getTipoDocumento().trim().equalsIgnoreCase("RUC"))
                                {
                                    // Fila PERSONANATURAL - 1
                                    celda1 = new PdfPCell(new Paragraph("     Nombre(s) Completos: " , arial_normal_8));
                                    celda1.setColspan(12);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 2
                                    celda1 = new PdfPCell(new Paragraph("     Apellido Paterno: " , arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("     Apellido Materno: " , arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 3
                                    celda1 = new PdfPCell(new Paragraph("     Tipo Documento de Identidad (DNI)(CE): ", arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("    Número : " , arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);
                                    
                                    // Fila PERSONANATURAL - 4
                                    celda1 = new PdfPCell(new Paragraph("     Del cónyuge o conviviente: ", arial_normal_8));
                                    celda1.setColspan(12);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 5
                                    celda1 = new PdfPCell(new Paragraph("     Nombre(s) completos : "  , arial_normal_8));
                                    celda1.setColspan(12);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 6
                                    celda1 = new PdfPCell(new Paragraph("     Apellido Paterno: " , arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("     Apellido Materno: ", arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 7
                                    celda1 = new PdfPCell(new Paragraph("     Tipo Documento de Identidad (DNI)(CE): ", arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("    Número: ", arial_normal_8));
                                    celda1.setColspan(6);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 8
                                    celda1 = new PdfPCell(new Paragraph("     Dirección / Domicilio: " , arial_normal_8));
                                    celda1.setColspan(12);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 9
                                    celda1 = new PdfPCell(new Paragraph("     Departamento: ", arial_normal_8));
                                    celda1.setColspan(4);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("     Provincia: ", arial_normal_8));
                                    celda1.setColspan(4);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("     Distrito : ", arial_normal_8));
                                    celda1.setColspan(4);
                                    table.addCell(celda1);

                                    // Fila PERSONANATURAL - 10
                                    celda1 = new PdfPCell(new Paragraph("     Referencia : ", arial_normal_8));
                                    celda1.setColspan(12);
                                    table.addCell(celda1);
                                }
                            
                            
                            
                            //---------------- AGREGANDO TABLA
                            document.add(table);
                            //----------------
                            
                            /* TABLA PERSONA JURÍDICA */
                            document.add(new Paragraph(" PERSONA JURÍDICA", arial_negrita));
                            document.add(new Paragraph("  ", arial_normal_3));
                            table = new PdfPTable(12);
                            table.setWidthPercentage(100);
                            
                            if(cliente.getTipoDocumento().trim().equalsIgnoreCase("DNI"))
                            {
                                // Fila PERSONAJURIDICA - 1
                                celda1 = new PdfPCell(new Paragraph("     Razón o Denominación Social(completa y siglas): " , arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 2
                                celda1 = new PdfPCell(new Paragraph("     RUC : ", arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Representates Legales: ", arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                
                                // Fila PERSONAJURIDICA - 3
                                celda1 = new PdfPCell(new Paragraph("     Nombres y apellido completos: " , arial_normal_8));
                                celda1.setColspan(9);
                                celda1.setBorder(Rectangle.LEFT);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     DNI N°: " , arial_normal_8));
                                celda1.setBorder(Rectangle.RIGHT);
                                celda1.setColspan(3);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 4
                                celda1 = new PdfPCell(new Paragraph("     Nombres y apellido completos: " , arial_normal_8));
                                celda1.setColspan(9);
                                celda1.setBorder(Rectangle.LEFT);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     DNI N°: " , arial_normal_8));
                                celda1.setBorder(Rectangle.RIGHT);
                                celda1.setColspan(3);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 5
                                celda1 = new PdfPCell(new Paragraph("     Nombres y apellido completos: " , arial_normal_8));
                                celda1.setColspan(9);
                                celda1.setBorder(Rectangle.LEFT);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     DNI N°: ", arial_normal_8));
                                celda1.setColspan(3);
                                celda1.setBorder(Rectangle.RIGHT);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 6
                                celda1 = new PdfPCell(new Paragraph("     Poderes inscritos en: " , arial_normal_8));
                                celda1.setColspan(6);
                                celda1.setBorder(Rectangle.NO_BORDER);
                                celda1.enableBorderSide(Rectangle.LEFT);
                                celda1.enableBorderSide(Rectangle.TOP);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("    del Registro de Personas Jurídicas de: " , arial_normal_8));
                                celda1.setColspan(6);
                                celda1.setBorder(Rectangle.NO_BORDER);
                                celda1.enableBorderSide(Rectangle.RIGHT);
                                celda1.enableBorderSide(Rectangle.TOP);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 7
                                celda1 = new PdfPCell(new Paragraph("     Dirección / Domicilio: " , arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 8
                                celda1 = new PdfPCell(new Paragraph("     Departamento: " , arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Provincia: " , arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Distrito : " , arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 9
                                celda1 = new PdfPCell(new Paragraph("     Referencia : " , arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);
                            }
                            else
                            {
                                // Fila PERSONAJURIDICA - 1
                                celda1 = new PdfPCell(new Paragraph("     Razón o Denominación Social(completa y siglas): " + cliente.getNombCliente() , arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 2
                                celda1 = new PdfPCell(new Paragraph("     RUC : " + cliente.getNumDocumento().trim(), arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Representates Legales: ", arial_normal_8));
                                celda1.setColspan(6);
                                table.addCell(celda1);
                                
                                // Fila PERSONAJURIDICA - 3
                                celda1 = new PdfPCell(new Paragraph("     Nombres y apellido completos: " , arial_normal_8));
                                celda1.setColspan(9);
                                celda1.setBorder(Rectangle.LEFT);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     DNI N°: " , arial_normal_8));
                                celda1.setBorder(Rectangle.RIGHT);
                                celda1.setColspan(3);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 4
                                celda1 = new PdfPCell(new Paragraph("     Nombres y apellido completos: " , arial_normal_8));
                                celda1.setColspan(9);
                                celda1.setBorder(Rectangle.LEFT);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     DNI N°: " , arial_normal_8));
                                celda1.setBorder(Rectangle.RIGHT);
                                celda1.setColspan(3);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 5
                                celda1 = new PdfPCell(new Paragraph("     Nombres y apellido completos: " , arial_normal_8));
                                celda1.setColspan(9);
                                celda1.setBorder(Rectangle.LEFT);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     DNI N°: ", arial_normal_8));
                                celda1.setColspan(3);
                                celda1.setBorder(Rectangle.RIGHT);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 6
                                celda1 = new PdfPCell(new Paragraph("     Poderes inscritos en: " , arial_normal_8));
                                celda1.setColspan(6);
                                celda1.setBorder(Rectangle.NO_BORDER);
                                celda1.enableBorderSide(Rectangle.LEFT);
                                celda1.enableBorderSide(Rectangle.TOP);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("    del Registro de Personas Jurídicas de: " , arial_normal_8));
                                celda1.setColspan(6);
                                celda1.setBorder(Rectangle.NO_BORDER);
                                celda1.enableBorderSide(Rectangle.RIGHT);
                                celda1.enableBorderSide(Rectangle.TOP);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 7
                                celda1 = new PdfPCell(new Paragraph("     Dirección / Domicilio: " + cliente.getDirecCliente(), arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 8
                                celda1 = new PdfPCell(new Paragraph("     Departamento: " +cliente.getClienteDepartamento(), arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Provincia: " +cliente.getClienteProvincia(), arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);
                                celda1 = new PdfPCell(new Paragraph("     Distrito : " + cliente.getClienteDistrito(), arial_normal_8));
                                celda1.setColspan(4);
                                table.addCell(celda1);

                                // Fila PERSONAJURIDICA - 9
                                celda1 = new PdfPCell(new Paragraph("     Referencia : " + cliente.getReferCliente(), arial_normal_8));
                                celda1.setColspan(12);
                                table.addCell(celda1);
                            }
                            
                            //---------------- AGREGANDO TABLA
                            document.add(table);
                            //----------------
                            
                            document.add(new Paragraph("  ", arial_normal_8));
                            document.add(new Paragraph("       VI. INFORMACIÓN DE LA LÍNEA DE CRÉDITO:", arial_negrita));
                            document.add(new Paragraph("  ", arial_normal_8));
                            
                            /* TABLA LÍNEA DE CRÉDITO */
                            table = new PdfPTable(12);
                            table.setWidthPercentage(100);
                            
                            // Fila LINEACREDITO - 1
                            celda1 = new PdfPCell(new Paragraph("     Moneda y Monto de Línea de Crédito: " + cliente.getNomMoneda()+"     "+cliente.getMoneda() +"  "+ cliente.getMontoPrestamoFormateado(), arial_normal_8));
                            celda1.setColspan(6);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Periodo de Gracia: " , arial_normal_8));
                            celda1.setColspan(3);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(" Fecha de Vencimiento: " + cliente.getFechaVencimiento(), arial_normal_8));
                            celda1.setColspan(3);
                            table.addCell(celda1);
                            
                            // Fila LINEACREDITO - 2
                            celda1 = new PdfPCell(new Paragraph("     Tasa efectiva anual - TEA - Compensatoria: " + cliente.getTasaIntCompenFormateado()+" %", arial_normal_8));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.LEFT);
                            celda1.enableBorderSide(Rectangle.RIGHT);
                            table.addCell(celda1);
                            
                            // Fila LINEACREDITO - 3
                            celda1 = new PdfPCell(new Paragraph("    a) Fija:", arial_normal_8));
                            celda1.setColspan(2);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.LEFT);
                            table.addCell(celda1);
                            //--
                            PdfPTable tableMini = new PdfPTable(1);
                            celda1 = new PdfPCell(new Paragraph("X", arial_normal_8));
                            tableMini.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(tableMini);
                            celda1.setColspan(2);
                            celda1.setPaddingBottom(5);
                            celda1.setPaddingTop(5);
                            celda1.setPaddingLeft(35);
                            celda1.setPaddingRight(35);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("    b) Variables * :", arial_normal_8));
                            celda1.setColspan(2);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            //--
                            tableMini = new PdfPTable(1);
                            celda1 = new PdfPCell(new Paragraph(" ", arial_normal_8));
                            tableMini.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(tableMini);
                            celda1.setColspan(2);
                            celda1.setPaddingBottom(5);
                            celda1.setPaddingTop(5);
                            celda1.setPaddingLeft(35);
                            celda1.setPaddingRight(35);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("    (*) Esta tasas se recalcula trimestralmente", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.RIGHT);
                            table.addCell(celda1);
                            
                            // Fila LINEACREDITO - 4
                            celda1 = new PdfPCell(new Paragraph("     Tasa de costo efectivo anual-TCEA: ", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.TOP);
                            celda1.enableBorderSide(Rectangle.LEFT);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("Tasa efectiva anual-TEA-Moratoria:", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.TOP);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("Forma de cancelación (vencimiento o cuota):", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.TOP);
                            celda1.enableBorderSide(Rectangle.RIGHT);
                            table.addCell(celda1);
                            
                            // Fila LINEACREDITO - 5
//                            celda1 = new PdfPCell(new Paragraph("     " + cliente.getTasaIntCompenFormateado()+" % TEA", arial_normal_8));
                            celda1 = new PdfPCell(new Paragraph("     " + cliente.getTasaCostEfectAnualFormateado()+" % TCEA", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.LEFT);
                            celda1.enableBorderSide(Rectangle.BOTTOM);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph(cliente.getTasaIntMoratFormateado()+" % TEA", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.BOTTOM);
                            table.addCell(celda1);
                            if (cliente.getCuotas().size()>2)
                                celda1 = new PdfPCell(new Paragraph("CUOTAS", arial_normal_8));
                            else
                                if (cliente.getCuotas().size()==2)
                                    celda1 = new PdfPCell(new Paragraph("VENCIMIENTO", arial_normal_8));
                            celda1.setColspan(4);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.RIGHT);
                            celda1.enableBorderSide(Rectangle.BOTTOM);
                            table.addCell(celda1);
                            
                            //---------------- AGREGANDO TABLA
                            document.add(table);
                            //----------------
                            
                            document.add(new Paragraph("  ", arial_normal_8));
                            document.add(new Paragraph("  ", arial_normal_3));
                            
                            /* TABLA PLAN DESEMBOLSO */
                            table = new PdfPTable(12);
                            table.setWidthPercentage(100);
                            
                            // Fila PLANDESEMBOLSO - 1
                            celda1 = new PdfPCell(new Paragraph("     PLAN DE DESEMBOLSO ", arial_negrita_8));
                            celda1.setColspan(3);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.TOP);
                            celda1.enableBorderSide(Rectangle.LEFT);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("(Sujeto a modificaciones conforme se desarrolle el proceso productivo)", arial_normal_8));
                            celda1.setColspan(9);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.TOP);
                            celda1.enableBorderSide(Rectangle.RIGHT);
                            table.addCell(celda1);
                            
                            // Fila PLANDESEMBOLSO - 2
                            celda1 = new PdfPCell(new Paragraph("     Se entregará adicionalmente un cronograma de pagos, conforme se vayan realizando los desembolsos del crédito", arial_normal_8));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            celda1.enableBorderSide(Rectangle.BOTTOM);
                            celda1.enableBorderSide(Rectangle.LEFT);
                            celda1.enableBorderSide(Rectangle.RIGHT);
                            table.addCell(celda1);
                            
                            // Fila PLANDESEMBOLSO - 3
                            celda1 = new PdfPCell(new Paragraph("Desde", arial_negrita_8));
                            celda1.setColspan(4);
                            celda1.setHorizontalAlignment(Element.ALIGN_CENTER);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("Hasta", arial_negrita_8));
                            celda1.setColspan(4);
                            celda1.setHorizontalAlignment(Element.ALIGN_CENTER);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("Monto de Desembolso", arial_negrita_8));
                            celda1.setColspan(4);
                            celda1.setHorizontalAlignment(Element.ALIGN_CENTER);
                            table.addCell(celda1);
                            
                            // Fila PLANDESEMBOLSO - 4...N
                            if(cliente.getPlanDesembolsos()!=null && cliente.getPlanDesembolsos().size()>0) {
                                for(int q=0; q<cliente.getPlanDesembolsos().size(); q++) {
                                    celda1 = new PdfPCell(new Paragraph("     " + cliente.getPlanDesembolsos().getwlDesembolsosBean(q).getFechaInicio(), arial_normal_8));
                                    celda1.setColspan(4);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("     " + cliente.getPlanDesembolsos().getwlDesembolsosBean(q).getFechaFin(), arial_normal_8));
                                    celda1.setColspan(4);
                                    table.addCell(celda1);
                                    celda1 = new PdfPCell(new Paragraph("     " + cliente.getMoneda() +" "+ cliente.getPlanDesembolsos().getwlDesembolsosBean(q).getMontoDesembolsoFormateado(), arial_normal_8));
                                    celda1.setColspan(4);
                                    table.addCell(celda1);
                                }
                            }
                            
                            //---------------- AGREGANDO TABLA
                            document.add(table);
                            //----------------
                            
                            document.add(new Paragraph("  ", arial_normal_8));
                            document.add(new Paragraph("       VII. DATOS COMPLEMENTARIOS:", arial_negrita));
                            document.add(new Paragraph("  ", arial_normal_8));
                            
                            /* TABLA DATOS COMPLEMENTARIOS */
                            table = new PdfPTable(12);
                            table.setWidthPercentage(100);
                            
                            // Fila DATCOMPLEM - 1
                            celda1 = new PdfPCell(new Paragraph("     Asistente Técnico: " + cliente.getNombOperador(), arial_normal_8));
                            celda1.setColspan(9);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("     " + cliente.getTipoDocumentoOper()+": "+cliente.getNumDocumentoOper(), arial_normal_8));
                            celda1.setColspan(3);
                            table.addCell(celda1);
                            
                            //---------------- AGREGANDO TABLA
                            document.add(table);
                            //----------------
                            
                            String clientDepartamento = "";
                            if(cliente.getClienteDepartamento()!=null)
                                clientDepartamento = cliente.getClienteDepartamento().trim();
                            
                            document.add(new Paragraph("  ", arial_normal_8));
                            
                            /* TABLA DATOS FINALIZAR */
                            table = new PdfPTable(12);
                            table.setWidthPercentage(100);
                            
                            // Fila DATFINAL - 1
                            celda1 = new PdfPCell(new Paragraph("En caso el CLIENTE cumpla con todos los requisitos establecidos por EL BANCO"+
                                    " y la compañia aseguradora, los cuales  han sido"
                                    , arial_normal_8));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 2
                            celda1 = new PdfPCell(new Paragraph("previamente informados, sus obligaciones derivadas de este Contrato," +
                                    " contarán con las siguientes pólizas"
                                    , arial_normal_8));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 3
                            celda1 = new PdfPCell(new Paragraph("(MARCAR LAS QUE CORRESPONDAN):"
                                    , arial_negrita_8));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 5
                            //--
                            tableMini = new PdfPTable(1);
                            if(cliente.getCompAseguradora().trim().equals(""))
                                celda1 = new PdfPCell(new Paragraph(" ", arial_normal_12));
                            else
                                celda1 = new PdfPCell(new Paragraph(" X ", arial_normal_12));
                            tableMini.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(tableMini);
                            celda1.setColspan(2);
                            celda1.setPaddingBottom(5);
                            celda1.setPaddingTop(5);
                            celda1.setPaddingLeft(30);
                            celda1.setPaddingRight(30);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(new Paragraph("a)", arial_normal));
                            celda1.setColspan(1);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            if(cliente.getCompAseguradora().trim().equals(""))
                                celda1 = new PdfPCell(new Paragraph("Póliza de Vida Desgravamen emitida por _____________, Póliza N°___________", arial_normal));
                            else 
//                                celda1 = new PdfPCell(new Paragraph("Póliza de Vida Desgravamen emitida por ___"+cliente.getCompAseguradora().trim()+"__, Póliza N°__"+cliente.getNumPrestamo()+"__", arial_normal));
                                celda1 = new PdfPCell(new Paragraph("Póliza de Vida Desgravamen emitida por ___"+cliente.getCompAseguradora().trim()+"__, Póliza N°__"+cliente.getPoliza()+"__", arial_normal));
                            celda1.setColspan(10);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 6
                            //--
                            tableMini = new PdfPTable(1);
                            if((cliente.getSegAgricolaPoliza()).trim().length()>0)
                                celda1 = new PdfPCell(new Paragraph(" X ", arial_normal_12));
                            else
                                celda1 = new PdfPCell(new Paragraph(" ", arial_normal_12));                                
                            tableMini.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(tableMini);
                            celda1.setColspan(2);
                            celda1.setPaddingBottom(5);
                            celda1.setPaddingTop(5);
                            celda1.setPaddingLeft(30);
                            celda1.setPaddingRight(30);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(new Paragraph("b)", arial_normal));
                            celda1.setColspan(1);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            if((cliente.getSegAgricolaPoliza()).trim().length()>0)
                            {
                                celda1 = new PdfPCell(new Paragraph("Seguro Agrícola emitido por  ___"+cliente.getSegAgricolaCompania()+"__, Póliza N° ___"+cliente.getSegAgricolaPoliza()+"__", arial_normal));
                                celda1.setColspan(10);
                            }
                            else
                            {
                                celda1 = new PdfPCell(new Paragraph("Seguro Agrícola emitido por  ________________, Póliza N° _______________", arial_normal));
                                celda1.setColspan(10);
                            }
                            
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 7
                            //--
                            tableMini = new PdfPTable(1);
                            celda1 = new PdfPCell(new Paragraph(" ", arial_normal_12));
                            tableMini.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(tableMini);
                            celda1.setColspan(2);
                            celda1.setPaddingBottom(5);
                            celda1.setPaddingTop(5);
                            celda1.setPaddingLeft(30);
                            celda1.setPaddingRight(30);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            //--
                            celda1 = new PdfPCell(new Paragraph("c)", arial_normal));
                            celda1.setColspan(1);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("Póliza Multiriesgo emitada por ________________, N° _______________, por las garantías que se constituyan, de ser aplicable.", arial_normal));
                            celda1.setColspan(9);
                            celda1.setVerticalAlignment(Element.ALIGN_MIDDLE);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 8
                            celda1 = new PdfPCell(new Paragraph(" ", arial_normal_3));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 9
                            celda1 = new PdfPCell(new Paragraph("   ", arial_normal_8));
                            celda1.setColspan(1);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            celda1 = new PdfPCell(new Paragraph("Leí y recibí conforme este documento, siendo ____ de ____________ del 20___", arial_normal));
                            celda1.setColspan(11);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 10
                            celda1 = new PdfPCell(new Paragraph(" ", arial_normal_14));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            celda1 = new PdfPCell(new Paragraph(" ", arial_normal_14));
                            celda1.setColspan(12);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            
                            // Fila DATFINAL - 11
                            celda1 = new PdfPCell(new Paragraph("EL CLIENTE", arial_normal_10));
                            celda1.setColspan(6);
                            celda1.setHorizontalAlignment(Element.ALIGN_CENTER);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);
                            // AGRWLH 09/10/2017. Se retiró al conyuge como firmante, requerido por NReyes 
//                            celda1 = new PdfPCell(new Paragraph("EL CLIENTE (cónyuge)", arial_normal_10));
                            celda1 = new PdfPCell(new Paragraph("EL BANCO", arial_normal_10));
                            celda1.setColspan(6);
                            celda1.setHorizontalAlignment(Element.ALIGN_CENTER);
                            celda1.setBorder(Rectangle.NO_BORDER);
                            table.addCell(celda1);

                            
                            //---------------- AGREGANDO TABLA
                            document.add(table);
                            //----------------
                            
                            document.newPage();
                            
                        }
                        
//                        ************************Imagen de atención usuario 20151104**********************************
                          
//                        se utiliza este código si se invoca desde una pagina web
//                        String imageUrl = "http://www.agrobanco.com.pe/data/uploads/jpgs/atencion_cliente_2015.jpg";                                                
//                        Image image = Image.getInstance(new URL(imageUrl));                                              
                                                
//                        PRODUCCIÓN
//                        String imageUrl = "d:/PostDesembolsoPrint/img/oau_actual.jpg";                    // Actual
                        
//                        DESARROLLO
                        String imageUrl = "c:/PostDesembolsoPrint/img/oau_actual.jpg";                    // Actual
                        
                        Image image = Image.getInstance(imageUrl);

                        image.scalePercent(80f);
                        document.add(image);                        
                        document.newPage();
                        
                        
                        if(flag_OrdenPago==1 &&  flag_Liquidacion==1 &&  flag_Cronograma==1 &&  flag_Anexo==1) {
                            cont_PrintAllxCliente++;
                        }
                        
                    }   //  for
                    //YM D02 - SE ELIMINA LA LLAMADA A LOS METODOS QUE NO TIENEN IMPLEMENTACION
                    //if(clientes.size()==cont_PrintAllxCliente)
                    //    wlInicialDispatcher.ActulizarClientesXCadena(i_cadena,i_desembolso);
                } else        //      si es que no hay ningun cliente listo para desembolsar considerando los para metros pasados
                {
                    document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph("_____________________________________________________________________________________           ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph("                                                                                  ATENCIÓN                                                                                 ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph("                             Considerando los parámetros ingresados no se ha encontrado clientes  ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph("                             con desembolsos por cobrar. ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                    document.add(new Paragraph("_____________________________________________________________________________________           ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));                    
                }
            }
            
            if(flag_docsGeneradosXSolicitud==0 && clientes!=null && clientes.size()>0)         //  no se ha generado ningun documento
            {
                document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph("                _________________________________________________________________________________________           ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph("                                                                                  ATENCIÓN                                                                                 ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph("                                                       La Documentación Solicitada ya ha sido impresa.  ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph(" ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
                document.add(new Paragraph("                _________________________________________________________________________________________           ", new Font(Font.getFamily("ARIAL"), 10, Font.BOLD)));
            }
            
            document.close();
            // setting some response headers
            response.setHeader("Expires", "0");
            response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
            response.setHeader("Pragma", "public");            
            
            // setting the content type
            response.setContentType("application/pdf");
            // the contentlength is needed for MSIE!!!
            response.setContentLength(baos.size());
            // write ByteArrayOutputStream to the ServletOutputStream
            ServletOutputStream out = response.getOutputStream();
            baos.writeTo(out);
            out.flush();
        } catch(Exception e) {
            document.close();
            response.setHeader("Expires", "0");
            response.setHeader("Cache-Control", "must-revalidate, post-check=0, pre-check=0");
            response.setHeader("Pragma", "public");            
            response.setContentType("application/pdf");
            response.setContentLength(baos.size());            
            ServletOutputStream out = response.getOutputStream();
            baos.writeTo(out);
            out.flush();
            
            System.out.println("ERROR: PostDesembolsoPrint-->wlGeneraPrintServlet : Usuario=" + usuario+ " - " + e.toString() + " - " +e.getMessage() );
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
