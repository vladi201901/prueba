/*
 * wlCadenaArrayBean.java
 *
 * Created on 24 de enero de 2008, 10:27 AM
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

public class wlCadenaArrayBean extends Vector{
    
    /** Creates a new instance of wlCadenaArrayBean */
    public wlCadenaArrayBean() {
    }
    
    public wlCadenaBean getwlCadenaBean(int i)
    {
        return (wlCadenaBean)get(i);
    }
}
