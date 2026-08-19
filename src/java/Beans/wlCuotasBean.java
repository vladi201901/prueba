/*
 * wlCuotasBean.java
 *
 * Created on 5 de febrero de 2008, 10:16 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Beans;

/**
 *
 * @author wlinares
 */
public class wlCuotasBean {
    private int numCuota;
    private String fechaVencimiento;
    private String capital;
    private String interes;
    private String mora;
    private String itf;
    private String otros;
    private String montoCuota;
    private String monedaCuotas;
    private int periodicidad;
    private String segAgricola;
    private String segDesgravamen;
    private String asisTecnica;
    
    /** Creates a new instance of wlCuotasBean */
    
    public wlCuotasBean() {
    }

    public int getNumCuota() {
        return numCuota;
    }

    public void setNumCuota(int numCuota) {
        this.numCuota = numCuota;
    }

    public String getFechaVencimiento() {
        return fechaVencimiento;
    }

    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public String getMonedaCuotas() {
        return monedaCuotas;
    }

    public void setMonedaCuotas(String monedaCuotas) {
        this.monedaCuotas = monedaCuotas;
    }

    public String getMontoCuota() {
        return montoCuota;
    }

    public void setMontoCuota(String montoCuota) {
        this.montoCuota = montoCuota;
    }

    public String getCapital() {
        return capital;
    }

    public void setCapital(String capital) {
        this.capital = capital;
    }

    public String getInteres() {
        return interes;
    }

    public void setInteres(String interes) {
        this.interes = interes;
    }

    public String getMora() {
        return mora;
    }

    public void setMora(String mora) {
        this.mora = mora;
    }

    public String getItf() {
        return itf;
    }

    public void setItf(String itf) {
        this.itf = itf;
    }

    public String getOtros() {
        return otros;
    }

    public void setOtros(String otros) {
        this.otros = otros;
    }

    public int getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(int periodicidad) {
        this.periodicidad = periodicidad;
    }

    /**
     * @return the segAgricola
     */
    public String getSegAgricola() {
        return segAgricola;
    }

    /**
     * @param segAgricola the segAgricola to set
     */
    public void setSegAgricola(String segAgricola) {
        this.segAgricola = segAgricola;
    }

    /**
     * @return the segDesgravamen
     */
    public String getSegDesgravamen() {
        return segDesgravamen;
    }

    /**
     * @param segDesgravamen the segDesgravamen to set
     */
    public void setSegDesgravamen(String segDesgravamen) {
        this.segDesgravamen = segDesgravamen;
    }

    /**
     * @return the asisTecnica
     */
    public String getAsisTecnica() {
        return asisTecnica;
    }

    /**
     * @param asisTecnica the asisTecnica to set
     */
    public void setAsisTecnica(String asisTecnica) {
        this.asisTecnica = asisTecnica;
    }
    
}
