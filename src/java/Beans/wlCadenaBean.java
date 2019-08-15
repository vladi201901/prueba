/*
 * wlCadenaBean.java
 *
 * Created on 24 de enero de 2008, 10:29 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Beans;

/**
 *
 * @author Desarrollo
 */
public class wlCadenaBean {
    private int codigo=0;
    private String descrip="";
    private int numDesembolso=0;
    private int numIntegrantes=0;
    private int flagPrintCadena=0;
    
    /** Creates a new instance of wlCadenaBean */
    public wlCadenaBean() {
    }

    public String getDescrip() {
        return descrip;
    }

    public void setDescrip(String descrip) {
        this.descrip = descrip;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public int getNumDesembolso() {
        return numDesembolso;
    }

    public void setNumDesembolso(int numDesembolso) {
        this.numDesembolso = numDesembolso;
    }

    public int getNumIntegrantes() {
        return numIntegrantes;
    }

    public void setNumIntegrantes(int numIntegrantes) {
        this.numIntegrantes = numIntegrantes;
    }

    public int getFlagPrintCadena() {
        return flagPrintCadena;
    }

    public void setFlagPrintCadena(int flagPrintCadena) {
        this.flagPrintCadena = flagPrintCadena;
    }
    
}
