/*
 * wlGarantiasBean.java
 *
 * Created on 12 de febrero de 2008, 09:00 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Beans;

/**
 *
 * @author Desarrollo
 */
public class wlGarantiasBean {
    private String tipo;
    private String descripcion;
    private String moneda;
    private String importe;
    
    /** Creates a new instance of wlGarantiasBean */
    public wlGarantiasBean() {
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getMoneda() {
        return moneda;
    }

    public void setMoneda(String moneda) {
        this.moneda = moneda;
    }

    public String getImporte() {
        return importe;
    }

    public void setImporte(String importe) {
        this.importe = importe;
    }
    
}
