/*
 * wlDesembolsosArrayBean.java
 *
 * Created on 8 de febrero de 2008, 09:46 AM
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

public class wlDesembolsosArrayBean extends Vector{
    
    /** Creates a new instance of wlDesembolsosArrayBean */
    public wlDesembolsosArrayBean() {
    }
    
    public wlDesembolsosBean getwlDesembolsosBean(int i)
    {
        return (wlDesembolsosBean)get(i);
    }
    
}
