/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.klijent;

import so.klijent.*;
import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Klijent;
import so.AbstractSO;

/**
 *
 * @author Ari
 */
public class SOUpdateKlijent extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Klijent)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Klijent!");
        }
        
        Klijent k = (Klijent) ado;

    /*    if (n.getCenaPoDanu() < 20 || n.getCenaPoDanu() > 1000) {
            throw new Exception("Cena po danu mora biti izmedju 20€ i 1000€!");
        }
      */  
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().update(ado);
    }

}
