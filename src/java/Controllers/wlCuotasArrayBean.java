/*
 * wlCuotasArrayBean.java
 *
 * Created on 5 de febrero de 2008, 10:29 AM
 *
 * To change this template, choose Tools | Template Manager
 * and open the template in the editor.
 */

package Controllers;

/**
 *
 * @author wlinares
 */
import Beans.*;
import java.util.Vector;

public class wlCuotasArrayBean extends Vector{
    
    /** Creates a new instance of wlCuotasArrayBean */
    public wlCuotasArrayBean() {
    }
 
    public wlCuotasBean getwlCuotasBean(int i)
    {
        return (wlCuotasBean)get(i);
    }
    
}
