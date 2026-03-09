/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package so.login;

import controller.ServerController;
import db.DBBroker;
import domain.AbstractDomainObject;
import domain.Agent;
import java.util.ArrayList;
import so.AbstractSO;

/**
 *
 * @author Ari
 */
public class SOLogin extends AbstractSO {

    Agent ulogovani;

    @Override
    protected void validate(AbstractDomainObject ado) throws Exception {
        if (!(ado instanceof Agent)) {
            throw new Exception("Prosledjeni objekat nije instanca klase Agent!");
        }

        Agent a = (Agent) ado;

        for (Agent agent : ServerController.getInstance().getUlogovaniAgenti()) {
            if (agent.getKorisnickoIme().equals(a.getKorisnickoIme())) {
                throw new Exception("Ovaj agent je vec ulogovan na sistem!");
            }
        }

    }

    @Override
    protected void execute(AbstractDomainObject ado) throws Exception {

        Agent a = (Agent) ado;

        ArrayList<Agent> agenti
                = (ArrayList<Agent>) (ArrayList<?>) DBBroker.getInstance().select(ado);

        for (Agent agent : agenti) {
            if (agent.getKorisnickoIme().equals(a.getKorisnickoIme())
                    && agent.getLozinka().equals(a.getLozinka())) {
                ulogovani = agent;
                ServerController.getInstance().getUlogovaniAgenti().add(agent);
                return;
            }
        }

        throw new Exception("Ne postoji agent sa tim kredencijalima.");

    }

    public Agent getUlogovani() {
        return ulogovani;
    }

}
