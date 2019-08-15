/*
 * wlDetalleDesembolsoBean.java
 *
 * Created on 4 de febrero de 2008, 12:05 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Beans;

/**
 *
 * @author wlinares
 */
public class wlDetalleDesembolsoBean {
    private String concepto;
    private String montoFormateado;
    private  float monto;
    
    /** Creates a new instance of wlDetalleDesembolsoBean */
    public wlDetalleDesembolsoBean() {
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getMontoFormateado() {
        return montoFormateado;
    }

    public void setMontoFormateado(String montoFormateado) {
        this.montoFormateado = montoFormateado;
    }

    public float getMonto() {
        return monto;
    }

    public void setMonto(float monto) {
        this.monto = monto;
    }

}
