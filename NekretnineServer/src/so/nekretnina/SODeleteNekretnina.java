/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.nekretnina;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Nekretnina;
import so.AbstractSO;

/**
 *
 * @author Ari
 */
public class SODeleteNekretnina extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Nekretnina)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Nekretnina!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().delete(ado);
    }

}
