/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import domain.Agent;
import domain.Iznajmljivanje;
import domain.Klijent;
import domain.Nekretnina;
import domain.StavkaIznajmljivanja;
import domain.TipNekretnine;
import domain.Usluga;
import java.util.ArrayList;
import so.iznajmljivanje.SOAddIznajmljivanje;
import so.iznajmljivanje.SODeleteIznajmljivanje;
import so.iznajmljivanje.SOGetAllIznajmljivanje;
import so.iznajmljivanje.SOUpdateIznajmljivanje;
import so.klijent.SOAddKlijent;
import so.klijent.SODeleteKlijent;
import so.klijent.SOGetAllKlijent;
import so.klijent.SOUpdateKlijent;
import so.login.SOLogin;
import so.nekretnina.SOAddNekretnina;
import so.nekretnina.SODeleteNekretnina;
import so.nekretnina.SOGetAllNekretnina;
import so.nekretnina.SOUpdateNekretnina;
import so.stavka_iznajmljivanja.SOGetAllStavkaIznajmljivanja;
import so.tip_nekretnine.SOGetAllTipNekretnine;
import so.usluga.SOGetAllUsluga;

/**
 *
 * @author Ari
 */
public class ServerController {

    private static ServerController instance;
    private ArrayList<Agent> ulogovaniAgenti = new ArrayList<>();

    private ServerController() {
    }

    public static ServerController getInstance() {
        if (instance == null) {
            instance = new ServerController();
        }
        return instance;
    }

    public ArrayList<Agent> getUlogovaniAgenti() {
        return ulogovaniAgenti;
    }

    public void setUlogovaniAgenti(ArrayList<Agent> ulogovaniAgenti) {
        this.ulogovaniAgenti = ulogovaniAgenti;
    }

    public Agent login(Agent agent) throws Exception {
        SOLogin so = new SOLogin();
        so.templateExecute(agent);
        return so.getUlogovani();
    }

    public void addNekretnina(Nekretnina nekretnina) throws Exception {
        (new SOAddNekretnina()).templateExecute(nekretnina);
    }

    public void addIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        (new SOAddIznajmljivanje()).templateExecute(iznajmljivanje);
    }
    
    public void addKlijent(Klijent klijent) throws Exception {
        (new SOAddKlijent()).templateExecute(klijent);
    }

    public void deleteNekretnina(Nekretnina nekretnina) throws Exception {
        (new SODeleteNekretnina()).templateExecute(nekretnina);
    }

    public void deleteIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        (new SODeleteIznajmljivanje()).templateExecute(iznajmljivanje);
    }
    
    public void deleteKlijent(Klijent klijent) throws Exception {
        (new SODeleteKlijent()).templateExecute(klijent);
    }

    public void updateNekretnina(Nekretnina nekretnina) throws Exception {
        (new SOUpdateNekretnina()).templateExecute(nekretnina);
    }

    public void updateIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        (new SOUpdateIznajmljivanje()).templateExecute(iznajmljivanje);
    }
    
    public void updateKlijent(Klijent klijent) throws Exception {
        (new SOUpdateKlijent()).templateExecute(klijent);
    }

    public ArrayList<Nekretnina> getAllNekretnina() throws Exception {
        SOGetAllNekretnina so = new SOGetAllNekretnina();
        so.templateExecute(new Nekretnina());
        return so.getLista();
    }

    public ArrayList<Iznajmljivanje> getAllIznajmljivanje() throws Exception {
        SOGetAllIznajmljivanje so = new SOGetAllIznajmljivanje();
        so.templateExecute(new Iznajmljivanje());
        return so.getLista();
    }

    public ArrayList<Usluga> getAllUsluga() throws Exception {
        SOGetAllUsluga so = new SOGetAllUsluga();
        so.templateExecute(new Usluga());
        return so.getLista();
    }

    public ArrayList<TipNekretnine> getAllTipNekretnine() throws Exception {
        SOGetAllTipNekretnine so = new SOGetAllTipNekretnine();
        so.templateExecute(new TipNekretnine());
        return so.getLista();
    }

    public ArrayList<StavkaIznajmljivanja> getAllStavkaIznajmljivanja() throws Exception {
        SOGetAllStavkaIznajmljivanja so = new SOGetAllStavkaIznajmljivanja();
        so.templateExecute(new StavkaIznajmljivanja());
        return so.getLista();
    }
    
    public ArrayList<Klijent> getAllKlijent() throws Exception {
        SOGetAllKlijent so = new SOGetAllKlijent();
        so.templateExecute(new Klijent());
        return so.getLista();
    }

    public void logout(Agent ulogovani) {
        ulogovaniAgenti.remove(ulogovani);
    }

}
