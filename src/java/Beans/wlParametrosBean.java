/*
 * wlParametrosBean.java
 *
 * Created on 30 de enero de 2008, 06:14 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Beans;

/**
 *
 * @author Desarrollo
 */
import Controllers.*;

public class wlParametrosBean {
    private int codCadena;
    private int numDesembolso;
    private String orden;
    private String liquidacion;
    private String cronograma;
    private String anexo;
    private wlCadenaArrayBean cadenas=null;
    
    /** Creates a new instance of wlParametrosBean */
    public wlParametrosBean() {
    }

    public int getCodCadena() {
        return codCadena;
    }

    public void setCodCadena(int codCadena) {
        this.codCadena = codCadena;
    }

    public int getNumDesembolso() {
        return numDesembolso;
    }

    public void setNumDesembolso(int numDesembolso) {
        this.numDesembolso = numDesembolso;
    }

    public String getOrden() {
        return orden;
    }

    public void setOrden(String orden) {
        this.orden = orden;
    }

    public String getLiquidacion() {
        return liquidacion;
    }

    public void setLiquidacion(String liquidacion) {
        this.liquidacion = liquidacion;
    }

    public String getCronograma() {
        return cronograma;
    }

    public void setCronograma(String cronograma) {
        this.cronograma = cronograma;
    }

    public String getAnexo() {
        return anexo;
    }

    public void setAnexo(String anexo) {
        this.anexo = anexo;
    }

    public wlCadenaArrayBean getCadenas() {
        return cadenas;
    }

    public void setCadenas(wlCadenaArrayBean cadenas) {
        this.cadenas = cadenas;
    }
    
}
