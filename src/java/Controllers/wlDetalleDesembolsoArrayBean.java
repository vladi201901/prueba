/*
 * wlDetalleDesembolsoArrayBean.java
 *
 * Created on 4 de febrero de 2008, 12:07 PM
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

public class wlDetalleDesembolsoArrayBean  extends Vector{
    
    /** Creates a new instance of wlDetalleDesembolsoArrayBean */
    public wlDetalleDesembolsoArrayBean() {
    }
    
    public  wlDetalleDesembolsoBean getwlDetalleDesembolsoBean(int i)
    {
        return (wlDetalleDesembolsoBean)get(i);
    }
}
