/*
 * wlGarantiasArrayBean.java
 *
 * Created on 12 de febrero de 2008, 09:01 AM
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

public class wlGarantiasArrayBean extends Vector{
    
    /** Creates a new instance of wlGarantiasArrayBean */
    public wlGarantiasArrayBean() {
    }
    
    public wlGarantiasBean getwlGarantiasBean(int i)
    {
        return (wlGarantiasBean)get(i);
    }
    
}
