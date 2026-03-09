/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.nekretnina;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Nekretnina;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Ari
 */
public class SOGetAllNekretnina extends AbstractSO {

    private ArrayList<Nekretnina> lista;

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Nekretnina)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Nekretnina!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        ArrayList<AbstractDomainObject> nekretnine = DBBroker.getInstance().select(ado);
        lista = (ArrayList<Nekretnina>) (ArrayList<?>) nekretnine;
    }

    public ArrayList<Nekretnina> getLista() {
        return lista;
    }

}
