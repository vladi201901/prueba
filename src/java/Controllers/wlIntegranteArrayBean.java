/*
 * wlIntegranteArrayBean.java
 *
 * Created on 24 de enero de 2008, 05:39 PM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Controllers;

/**
 *
 * @author Desarrollo
 */
import Beans.*;
import java.util.Vector;

public class wlIntegranteArrayBean extends Vector{
    
    /** Creates a new instance of wlIntegranteArrayBean */
    public wlIntegranteArrayBean() {
    }
    
    public wlIntegranteBean getwlIntegranteBean(int i)
    {
        return (wlIntegranteBean)get(i);
    }
}
