/*
 * wlIntegranteBean.java
 *
 * Created on 24 de enero de 2008, 04:04 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Beans;

/**
 *
 * @author wlinares
 */
import Controllers.*;

public class wlIntegranteBean {
    private String numPrestamo;
    private String numBanco;
    private String nombCliente;
    /*<INI:R0001>: MPALACIN 23/08/2013 */
    private String nom2Cliente;
    private String apePatCliente;
    private String apeMatCliente;
    /*<FIN:R0001>*/
    private String tipoDocumento;
    private String numDocumento;
    private String direcCliente;
    private String moneda;
    private String nomMoneda;
    private String tipoMoneda;
    private float monto;
    private String s_monto;
    private String s_montoFormateado;
    private float montoDesembolso;
    private String s_montoDesembolsoFormateado;
    private String nomMonto;
    private String fechaDeCobro;
    private String nomBancoDeCobro;
    private String nomOficinaDeCobro;
    private String direcOficinaDeCobro;
    private int clave;
    private String numOrdenPago;
    private String usuario;
    private String fechaImpresionOP;
    private String horaImpresionOP;
    private String fechaImpresionLD;
    private String horaImpresionLD;
    private String rucAgrobanco;
    private String fechaVencimiento;
    private String tasaIntCompenFormateado;
    private String tasaIntMoratFormateado;
    private String capitalAdeudado;
    private wlDetalleDesembolsoArrayBean detalleDesembolsoVector;
    private wlCuotasArrayBean cuotas;
    private int codCliente;
    private wlDesembolsosArrayBean planDesembolsos;
    private int codcadena;
    private String nombCadena;
    private String nombConyuge;
    private String tipoDocumentoCony;
    private String numDocumentoCony;
    private String ubigeoCliente;
    private String nombPredio;
    private String direcPredio;
    private String referPredio;
    private String ubigeoPredio;
    private String unidProduccion;
    private String cntProduccionFormateada;
    private String nombOperador;
    private String tipoDocumentoOper;
    private String numDocumentoOper;
    private String referCliente;
    private String tasaComisionDesembolso;
    private wlGarantiasArrayBean garantias;
    private String actividadFinanciar;
    private String clienteDepartamento;
    private String clienteProvincia;
    private String clienteDistrito;
    private String predioDepartamento;
    private String predioProvincia;
    private String predioDistrito;
    private String nomAbogado;
    private int numCuotas;
    private String montoPrestamoFormateado;     // es la suma de los desembolsos
    private String netoRecibidoCalculadoFormateado;
    private int flag_OrdenPago;
    private int flag_Liquidacion;
    private int flag_Cronograma;
    private int flag_Anexo;
    private int flag_Cadena;
    private String tipo_credito;
    private String flag_ITF;    //  me indica si a un credito se le aplica ITF o no
    private String tipoCultivo;
    private String compAseguradora;
    private String tasaCostEfectAnualFormateado;
    private String numeroPeriodicidad;
    private String terminoPeriodicidad;
    private int numPeriodicidad;
    private String flgPortes;
    private float mntPortes;
    private int esVentanilla;   //  11/09/2013  si es: 10, entonces el pago es por ventanilla de Agrobanco
    private String sClave;         //  04/08/2014 para evitar que se pierdan los ceros de la izquierda se tratará como caracter.
    private String esXVentanillaObligatorio;   //  Se validara en AGTAB, '70'  Si es 0 => no esta en la tabla, pero si devuelve ubigeo entonces si esta.
    private int iAnhoDesembolso;                //  28/12/2015, dependiendo del año de desembolso se considerará 15 o 30 dias para el vencimiento de la vigencia del desembolso.
    private String poliza;
    private String SegAgricolaCompania;
    private String SegAgricolaPoliza;
    private float montoFifppa;
    private String montoFifppaFormat;
    private float tasaPromocional;
    private String tasaPromocionalFormat;
    private float tasaDesgravamen;
    private String tasaDesgravamenFormat;
    private float tasaAgricola;
    private String tasaAgricolaFormat;
    private String estadoCivil;         //  1 SOLTERO  2 CASADO  3 DIVORCIADO  4 VIUDO   5 COHABITANDO
    
    /** Creates a new instance of wlIntegranteBean */
    public wlIntegranteBean() {
    }
    
    public String getNumPrestamo() {
        return numPrestamo;
    }
    
    public void setNumPrestamo(String numPrestamo) {
        this.numPrestamo = numPrestamo;
    }
    
    public String getNumBanco() {
        return numBanco;
    }
    
    public void setNumBanco(String numBanco) {
        this.numBanco = numBanco;
    }
    
    public String getNombCliente() {
        return nombCliente;
    }
    
    public void setNombCliente(String nombCliente) {
        this.nombCliente = nombCliente;
    }
    
    /*<INI:R0001>: MPALACIN 23/08/2013 */
    
    public String getNom2Cliente() {
        return nom2Cliente;
    }
    
    public void setNom2Cliente(String nom2Cliente) {
        this.nom2Cliente = nom2Cliente;
    }
    
    public String getApePatCliente() {
        return apePatCliente;
    }
    
    public void setApePatCliente(String apePatCliente) {
        this.apePatCliente = apePatCliente;
    }
    
    public String getApeMatCliente() {
        return apeMatCliente;
    }
    
    public void setApeMatCliente(String apeMatCliente) {
        this.apeMatCliente = apeMatCliente;
    }
    /*<FIN:R0001>*/
    
    public String getNomAbogado() {
        return nomAbogado;
    }
    
    public void setNomAbogado(String nomAbogado) {
        this.nomAbogado = nomAbogado;
    }
    public String getTipoDocumento() {
        return tipoDocumento;
    }
    
    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }
    
    public String getNumDocumento() {
        return numDocumento;
    }
    
    public void setNumDocumento(String numDocumento) {
        this.numDocumento = numDocumento;
    }
    
    public String getMoneda() {
        return moneda;
    }
    
    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }
    
    public float getMonto() {
        return monto;
    }
    
    public void setMonto(float monto) {
        this.monto = monto;
    }
    
    public String getNomMonto() {
        return nomMonto;
    }
    
    public void setNomMonto(String nomMonto) {
        this.nomMonto = nomMonto;
    }
    
    public String getFechaDeCobro() {
        return fechaDeCobro;
    }
    
    public void setFechaDeCobro(String fechaDeCobro) {
        this.fechaDeCobro = fechaDeCobro;
    }
    
    public String getNomBancoDeCobro() {
        return nomBancoDeCobro;
    }
    
    public void setNomBancoDeCobro(String nomBancoDeCobro) {
        this.nomBancoDeCobro = nomBancoDeCobro;
    }
    
    public String getNomOficinaDeCobro() {
        return nomOficinaDeCobro;
    }
    
    public void setNomOficinaDeCobro(String nomOficinaDeCobro) {
        this.nomOficinaDeCobro = nomOficinaDeCobro;
    }
    
    public String getDirecOficinaDeCobro() {
        return direcOficinaDeCobro;
    }
    
    public void setDirecOficinaDeCobro(String direcOficinaDeCobro) {
        this.direcOficinaDeCobro = direcOficinaDeCobro;
    }
    
    public int getClave() {
        return clave;
    }
    
    public void setClave(int clave) {
        this.clave = clave;
    }
    
    public String getNumOrdenPago() {
        return numOrdenPago;
    }
    
    public void setNumOrdenPago(String numOrdenPago) {
        this.numOrdenPago = numOrdenPago;
    }
    
    public String getUsuario() {
        return usuario;
    }
    
    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }
    
    public String getRucAgrobanco() {
        return rucAgrobanco;
    }
    
    public void setRucAgrobanco(String rucAgrobanco) {
        this.rucAgrobanco = rucAgrobanco;
    }
    
    public String getNomMoneda() {
        return nomMoneda;
    }
    
    public void setNomMoneda(String nomMoneda) {
        this.nomMoneda = nomMoneda;
    }
    
    public String getS_monto() {
        return s_monto;
    }
    
    public void setS_monto(String s_monto) {
        this.s_monto = s_monto;
    }
    
    public String getS_montoFormateado() {
        return s_montoFormateado;
    }
    
    public void setS_montoFormateado(String s_montoFormateado) {
        this.s_montoFormateado = s_montoFormateado;
    }
    
    public String getDirecCliente() {
        return direcCliente;
    }
    
    public void setDirecCliente(String direcCliente) {
        this.direcCliente = direcCliente;
    }
    
    public float getMontoDesembolso() {
        return montoDesembolso;
    }
    
    public void setMontoDesembolso(float montoDesembolso) {
        this.montoDesembolso = montoDesembolso;
    }
    
    public String getS_montoDesembolsoFormateado() {
        return s_montoDesembolsoFormateado;
    }
    
    public void setS_montoDesembolsoFormateado(String s_montoDesembolsoFormateado) {
        this.s_montoDesembolsoFormateado = s_montoDesembolsoFormateado;
    }
    
    public String getTipoMoneda() {
        return tipoMoneda;
    }
    
    public void setTipoMoneda(String tipoMoneda) {
        this.tipoMoneda = tipoMoneda;
    }
    
    public String getTasaIntCompenFormateado() {
        return tasaIntCompenFormateado;
    }
    
    public void setTasaIntCompenFormateado(String tasaIntCompenFormateado) {
        this.tasaIntCompenFormateado = tasaIntCompenFormateado;
    }
    
    public String getTasaIntMoratFormateado() {
        return tasaIntMoratFormateado;
    }
    
    public void setTasaIntMoratFormateado(String tasaIntMoratFormateado) {
        this.tasaIntMoratFormateado = tasaIntMoratFormateado;
    }
    
    public String getFechaVencimiento() {
        return fechaVencimiento;
    }
    
    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    
    public String getCapitalAdeudado() {
        return capitalAdeudado;
    }
    
    public void setCapitalAdeudado(String capitalAdeudado) {
        this.capitalAdeudado = capitalAdeudado;
    }
    
    public String getFechaImpresionOP() {
        return fechaImpresionOP;
    }
    
    public void setFechaImpresionOP(String fechaImpresionOP) {
        this.fechaImpresionOP = fechaImpresionOP;
    }
    
    public String getHoraImpresionOP() {
        return horaImpresionOP;
    }
    
    public void setHoraImpresionOP(String horaImpresionOP) {
        this.horaImpresionOP = horaImpresionOP;
    }
    
    public String getFechaImpresionLD() {
        return fechaImpresionLD;
    }
    
    public void setFechaImpresionLD(String fechaImpresionLD) {
        this.fechaImpresionLD = fechaImpresionLD;
    }
    
    public String getHoraImpresionLD() {
        return horaImpresionLD;
    }
    
    public void setHoraImpresionLD(String horaImpresionLD) {
        this.horaImpresionLD = horaImpresionLD;
    }
    
    public wlDetalleDesembolsoArrayBean getDetalleDesembolsoVector() {
        return detalleDesembolsoVector;
    }
    
    public void setDetalleDesembolsoVector(wlDetalleDesembolsoArrayBean detalleDesembolsoVector) {
        this.detalleDesembolsoVector = detalleDesembolsoVector;
    }
    
    public wlCuotasArrayBean getCuotas() {
        return cuotas;
    }
    
    public void setCuotas(wlCuotasArrayBean cuotas) {
        this.cuotas = cuotas;
    }
    
    public int getCodCliente() {
        return codCliente;
    }
    
    public void setCodCliente(int codCliente) {
        this.codCliente = codCliente;
    }
    
    public wlDesembolsosArrayBean getPlanDesembolsos() {
        return planDesembolsos;
    }
    
    public void setPlanDesembolsos(wlDesembolsosArrayBean planDesembolsos) {
        this.planDesembolsos = planDesembolsos;
    }
    
    public int getCodcadena() {
        return codcadena;
    }
    
    public void setCodcadena(int codcadena) {
        this.codcadena = codcadena;
    }
    
    public String getNombCadena() {
        return nombCadena;
    }
    
    public void setNombCadena(String nombCadena) {
        this.nombCadena = nombCadena;
    }
    
    public String getNombConyuge() {
        return nombConyuge;
    }
    
    public void setNombConyuge(String nombConyuge) {
        this.nombConyuge = nombConyuge;
    }
    
    public String getTipoDocumentoCony() {
        return tipoDocumentoCony;
    }
    
    public void setTipoDocumentoCony(String tipoDocumentoCony) {
        this.tipoDocumentoCony = tipoDocumentoCony;
    }
    
    public String getNumDocumentoCony() {
        return numDocumentoCony;
    }
    
    public void setNumDocumentoCony(String numDocumentoCony) {
        this.numDocumentoCony = numDocumentoCony;
    }
    
    public String getUbigeoCliente() {
        return ubigeoCliente;
    }
    
    public void setUbigeoCliente(String ubigeoCliente) {
        this.ubigeoCliente = ubigeoCliente;
    }
    
    public String getNombPredio() {
        return nombPredio;
    }
    
    public void setNombPredio(String nombPredio) {
        this.nombPredio = nombPredio;
    }
    
    public String getDirecPredio() {
        return direcPredio;
    }
    
    public void setDirecPredio(String direcPredio) {
        this.direcPredio = direcPredio;
    }
    
    public String getReferPredio() {
        return referPredio;
    }
    
    public void setReferPredio(String referPredio) {
        this.referPredio = referPredio;
    }
    
    public String getUbigeoPredio() {
        return ubigeoPredio;
    }
    
    public void setUbigeoPredio(String ubigeoPredio) {
        this.ubigeoPredio = ubigeoPredio;
    }
    
    public String getUnidProduccion() {
        return unidProduccion;
    }
    
    public void setUnidProduccion(String unidProduccion) {
        this.unidProduccion = unidProduccion;
    }
    
    public String getCntProduccionFormateada() {
        return cntProduccionFormateada;
    }
    
    public void setCntProduccionFormateada(String cntProduccionFormateada) {
        this.cntProduccionFormateada = cntProduccionFormateada;
    }
    
    public String getNombOperador() {
        return nombOperador;
    }
    
    public void setNombOperador(String nombOperador) {
        this.nombOperador = nombOperador;
    }
    
    public String getTipoDocumentoOper() {
        return tipoDocumentoOper;
    }
    
    public void setTipoDocumentoOper(String tipoDocumentoOper) {
        this.tipoDocumentoOper = tipoDocumentoOper;
    }
    
    public String getNumDocumentoOper() {
        return numDocumentoOper;
    }
    
    public void setNumDocumentoOper(String numDocumentoOper) {
        this.numDocumentoOper = numDocumentoOper;
    }
    
    public String getReferCliente() {
        return referCliente;
    }
    
    public void setReferCliente(String referCliente) {
        this.referCliente = referCliente;
    }
    
    public String getTasaComisionDesembolso() {
        return tasaComisionDesembolso;
    }
    
    public void setTasaComisionDesembolso(String tasaComisionDesembolso) {
        this.tasaComisionDesembolso = tasaComisionDesembolso;
    }
    
    public wlGarantiasArrayBean getGarantias() {
        return garantias;
    }
    
    public void setGarantias(wlGarantiasArrayBean garantias) {
        this.garantias = garantias;
    }
    
    public String getActividadFinanciar() {
        return actividadFinanciar;
    }
    
    public void setActividadFinanciar(String actividadFinanciar) {
        this.actividadFinanciar = actividadFinanciar;
    }
    
    public String getClienteDepartamento() {
        return clienteDepartamento;
    }
    
    public void setClienteDepartamento(String clienteDepartamento) {
        this.clienteDepartamento = clienteDepartamento;
    }
    
    public String getClienteProvincia() {
        return clienteProvincia;
    }
    
    public void setClienteProvincia(String clienteProvincia) {
        this.clienteProvincia = clienteProvincia;
    }
    
    public String getClienteDistrito() {
        return clienteDistrito;
    }
    
    public void setClienteDistrito(String clienteDistrito) {
        this.clienteDistrito = clienteDistrito;
    }
    
    public String getPredioDepartamento() {
        return predioDepartamento;
    }
    
    public void setPredioDepartamento(String predioDepartamento) {
        this.predioDepartamento = predioDepartamento;
    }
    
    public String getPredioProvincia() {
        return predioProvincia;
    }
    
    public void setPredioProvincia(String predioProvincia) {
        this.predioProvincia = predioProvincia;
    }
    
    public String getPredioDistrito() {
        return predioDistrito;
    }
    
    public void setPredioDistrito(String predioDistrito) {
        this.predioDistrito = predioDistrito;
    }
    
    public int getNumCuotas() {
        return numCuotas;
    }
    
    public void setNumCuotas(int numCuotas) {
        this.numCuotas = numCuotas;
    }
    
    public String getMontoPrestamoFormateado() {
        return montoPrestamoFormateado;
    }
    
    public void setMontoPrestamoFormateado(String montoPrestamoFormateado) {
        this.montoPrestamoFormateado = montoPrestamoFormateado;
    }
    
    public String getNetoRecibidoCalculadoFormateado() {
        return netoRecibidoCalculadoFormateado;
    }
    
    public void setNetoRecibidoCalculadoFormateado(String netoRecibidoCalculadoFormateado) {
        this.netoRecibidoCalculadoFormateado = netoRecibidoCalculadoFormateado;
    }
    
    public int getFlag_OrdenPago() {
        return flag_OrdenPago;
    }
    
    public void setFlag_OrdenPago(int flag_OrdenPago) {
        this.flag_OrdenPago = flag_OrdenPago;
    }
    
    public int getFlag_Liquidacion() {
        return flag_Liquidacion;
    }
    
    public void setFlag_Liquidacion(int flag_Liquidacion) {
        this.flag_Liquidacion = flag_Liquidacion;
    }
    
    public int getFlag_Cronograma() {
        return flag_Cronograma;
    }
    
    public void setFlag_Cronograma(int flag_Cronograma) {
        this.flag_Cronograma = flag_Cronograma;
    }
    
    public int getFlag_Anexo() {
        return flag_Anexo;
    }
    
    public void setFlag_Anexo(int flag_Anexo) {
        this.flag_Anexo = flag_Anexo;
    }
    
    public int getFlag_Cadena() {
        return flag_Cadena;
    }
    
    public void setFlag_Cadena(int flag_Cadena) {
        this.flag_Cadena = flag_Cadena;
    }
    
    public String getTipo_credito() {
        return tipo_credito;
    }
    
    public void setTipo_credito(String tipo_credito) {
        this.tipo_credito = tipo_credito;
    }
    
    public String getFlag_ITF() {
        return flag_ITF;
    }
    
    public void setFlag_ITF(String flag_ITF) {
        this.flag_ITF = flag_ITF;
    }
    
    public String getTipoCultivo() {
        return tipoCultivo;
    }
    
    public void setTipoCultivo(String tipoCultivo) {
        this.tipoCultivo = tipoCultivo;
    }
    
    public String getCompAseguradora() {
        return compAseguradora;
    }
    
    public void setCompAseguradora(String compAseguradora) {
        this.compAseguradora = compAseguradora;
    }
    
    public String getTasaCostEfectAnualFormateado() {
        return tasaCostEfectAnualFormateado;
    }
    
    public void setTasaCostEfectAnualFormateado(String tasaCostEfectAnualFormateado) {
        this.tasaCostEfectAnualFormateado = tasaCostEfectAnualFormateado;
    }
    
    public String getNumeroPeriodicidad() {
        return numeroPeriodicidad;
    }
    
    public void setNumeroPeriodicidad(String numeroPeriodicidad) {
        this.numeroPeriodicidad = numeroPeriodicidad;
    }
    
    public String getTerminoPeriodicidad() {
        return terminoPeriodicidad;
    }
    
    public void setTerminoPeriodicidad(String terminoPeriodicidad) {
        this.terminoPeriodicidad = terminoPeriodicidad;
    }
    
    public int getNumPeriodicidad() {
        return numPeriodicidad;
    }
    
    public void setNumPeriodicidad(int numPeriodicidad) {
        this.numPeriodicidad = numPeriodicidad;
    }
    
    public String getFlgPortes() {
        return flgPortes;
    }
    
    public void setFlgPortes(String flgPortes) {
        this.flgPortes = flgPortes;
    }
    
    public float getMntPortes() {
        return mntPortes;
    }
    
    public void setMntPortes(float mntPortes) {
        this.mntPortes = mntPortes;
    }

    public int getEsVentanilla() {
        return esVentanilla;
    }

    public void setEsVentanilla(int esVentanilla) {
        this.esVentanilla = esVentanilla;
    }

    public String getSClave() {
        return sClave;
    }

    public void setSClave(String sClave) {
        this.sClave = sClave;
    }

    public String getEsXVentanillaObligatorio() {
        return esXVentanillaObligatorio;
    }

    public void setEsXVentanillaObligatorio(String esXVentanillaObligatorio) {
        this.esXVentanillaObligatorio = esXVentanillaObligatorio;
    }

    public int getIAnhoDesembolso() {
        return iAnhoDesembolso;
    }

    public void setIAnhoDesembolso(int iAnhoDesembolso) {
        this.iAnhoDesembolso = iAnhoDesembolso;
    }

    /**
     * @return the poliza
     */
    public String getPoliza() {
        return poliza;
    }

    /**
     * @param poliza the poliza to set
     */
    public void setPoliza(String poliza) {
        this.poliza = poliza;
    }

    /**
     * @return the SegAgricolaCompania
     */
    public String getSegAgricolaCompania() {
        return SegAgricolaCompania;
    }

    /**
     * @param SegAgricolaCompania the SegAgricolaCompania to set
     */
    public void setSegAgricolaCompania(String SegAgricolaCompania) {
        this.SegAgricolaCompania = SegAgricolaCompania;
    }

    /**
     * @return the SegAgricolaPoliza
     */
    public String getSegAgricolaPoliza() {
        return SegAgricolaPoliza;
    }

    /**
     * @param SegAgricolaPoliza the SegAgricolaPoliza to set
     */
    public void setSegAgricolaPoliza(String SegAgricolaPoliza) {
        this.SegAgricolaPoliza = SegAgricolaPoliza;
    }

    /**
     * @return the montoFifppa
     */
    public float getMontoFifppa() {
        return montoFifppa;
    }

    /**
     * @param montoFifppa the montoFifppa to set
     */
    public void setMontoFifppa(float montoFifppa) {
        this.montoFifppa = montoFifppa;
    }

    /**
     * @return the montoFifppaFormat
     */
    public String getMontoFifppaFormat() {
        return montoFifppaFormat;
    }

    /**
     * @param montoFifppaFormat the montoFifppaFormat to set
     */
    public void setMontoFifppaFormat(String montoFifppaFormat) {
        this.montoFifppaFormat = montoFifppaFormat;
    }

    /**
     * @return the tasaPromocional
     */
    public float getTasaPromocional() {
        return tasaPromocional;
    }

    /**
     * @param tasaPromocional the tasaPromocional to set
     */
    public void setTasaPromocional(float tasaPromocional) {
        this.tasaPromocional = tasaPromocional;
    }

    /**
     * @return the tasaPromocionalFormat
     */
    public String getTasaPromocionalFormat() {
        return tasaPromocionalFormat;
    }

    /**
     * @param tasaPromocionalFormat the tasaPromocionalFormat to set
     */
    public void setTasaPromocionalFormat(String tasaPromocionalFormat) {
        this.tasaPromocionalFormat = tasaPromocionalFormat;
    }

    /**
     * @return the tasaDesgravamen
     */
    public float getTasaDesgravamen() {
        return tasaDesgravamen;
    }

    /**
     * @param tasaDesgravamen the tasaDesgravamen to set
     */
    public void setTasaDesgravamen(float tasaDesgravamen) {
        this.tasaDesgravamen = tasaDesgravamen;
    }

    /**
     * @return the tasaDesgravamenFormat
     */
    public String getTasaDesgravamenFormat() {
        return tasaDesgravamenFormat;
    }

    /**
     * @param tasaDesgravamenFormat the tasaDesgravamenFormat to set
     */
    public void setTasaDesgravamenFormat(String tasaDesgravamenFormat) {
        this.tasaDesgravamenFormat = tasaDesgravamenFormat;
    }

    /**
     * @return the tasaAgricola
     */
    public float getTasaAgricola() {
        return tasaAgricola;
    }

    /**
     * @param tasaAgricola the tasaAgricola to set
     */
    public void setTasaAgricola(float tasaAgricola) {
        this.tasaAgricola = tasaAgricola;
    }

    /**
     * @return the tasaAgricolaFormat
     */
    public String getTasaAgricolaFormat() {
        return tasaAgricolaFormat;
    }

    /**
     * @param tasaAgricolaFormat the tasaAgricolaFormat to set
     */
    public void setTasaAgricolaFormat(String tasaAgricolaFormat) {
        this.tasaAgricolaFormat = tasaAgricolaFormat;
    }

    /**
     * @return the estadoCivil
     */
    public String getEstadoCivil() {
        return estadoCivil;
    }

    /**
     * @param estadoCivil the estadoCivil to set
     */
    public void setEstadoCivil(String estadoCivil) {
        this.estadoCivil = estadoCivil;
    }


    
}