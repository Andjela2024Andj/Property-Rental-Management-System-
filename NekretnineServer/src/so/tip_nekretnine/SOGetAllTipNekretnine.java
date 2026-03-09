/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.tip_nekretnine;

import db.DBBroker;
import domain.AbstractDomainObject;
import domain.TipNekretnine;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Ari
 */
public class SOGetAllTipNekretnine extends AbstractSO {

    private ArrayList<TipNekretnine> lista;

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof TipNekretnine)) {
            throw new Exception("Prosledjeni objekat nije instanca klase TipNekretnine!");
        }
    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {
        ArrayList<AbstractDomainObject> tipoviNekretnina = DBBroker.getInstance().select(ado);
        lista = (ArrayList<TipNekretnine>) (ArrayList<?>) tipoviNekretnina;
    }

    public ArrayList<TipNekretnine> getLista() {
        return lista;
    }

}
