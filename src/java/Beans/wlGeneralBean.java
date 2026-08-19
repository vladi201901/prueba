/*
 * wlGeneralBean.java
 *
 * Created on 23 de enero de 2008, 11:26 AM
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

public class wlGeneralBean {
    private String usuario;
    private String password;
    private int tipo_usuario;
    private int codAgencia;
    private String nomAgencia;
    private String codFuncionario;
    private String nomFuncionario;
    private String codCear;
    private String nomCear;
    private wlCadenaArrayBean cadenas=null;
    private int flag;
    private String tieneCajero;
    private int codPerfil;
    
    /** Creates a new instance of wlGeneralBean */
    public wlGeneralBean() {
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getCodAgencia() {
        return codAgencia;
    }

    public void setCodAgencia(int codAgencia) {
        this.codAgencia = codAgencia;
    }

    public String getCodFuncionario() {
        return codFuncionario;
    }

    public void setCodFuncionario(String codFuncionario) {
        this.codFuncionario = codFuncionario;
    }

    public String getNomAgencia() {
        return nomAgencia;
    }

    public void setNomAgencia(String nomAgencia) {
        this.nomAgencia = nomAgencia;
    }

    public String getNomFuncionario() {
        return nomFuncionario;
    }

    public void setNomFuncionario(String nomFuncionario) {
        this.nomFuncionario = nomFuncionario;
    }

    public wlCadenaArrayBean getCadenas() {
        return cadenas;
    }

    public void setCadenas(wlCadenaArrayBean cadenas) {
        this.cadenas = cadenas;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getCodCear() {
        return codCear;
    }

    public void setCodCear(String codCear) {
        this.codCear = codCear;
    }

    public String getNomCear() {
        return nomCear;
    }

    public void setNomCear(String nomCear) {
        this.nomCear = nomCear;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public int getTipo_usuario() {
        return tipo_usuario;
    }

    public void setTipo_usuario(int tipo_usuario) {
        this.tipo_usuario = tipo_usuario;
    }

    public String getTieneCajero() {
        return tieneCajero;
    }

    public void setTieneCajero(String tieneCajero) {
        this.tieneCajero = tieneCajero;
    }

    /**
     * @return the codPerfil
     */
    public int getCodPerfil() {
        return codPerfil;
    }

    /**
     * @param codPerfil the codPerfil to set
     */
    public void setCodPerfil(int codPerfil) {
        this.codPerfil = codPerfil;
    }
    
}
