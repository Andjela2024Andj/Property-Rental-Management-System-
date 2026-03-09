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
public class SOAddNekretnina extends AbstractSO {

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Nekretnina)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Nekretnina!");
        }

        Nekretnina n = (Nekretnina) ado;

        if (n.getKvadratura() < 20 || n.getKvadratura() > 10000) {
            throw new Exception("Kvadratura mora biti izmedju 20 i 10000 kvadrata!");
        }

        if (n.getCenaPoDanu() < 20 || n.getCenaPoDanu() > 1000) {
            throw new Exception("Cena po danu mora biti izmedju 20€ i 1000€!");
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        DBBroker.getInstance().insert(ado);
    }

}
