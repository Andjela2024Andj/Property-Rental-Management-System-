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
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import session.Session;
import transfer.Request;
import transfer.Response;
import transfer.util.ResponseStatus;
import transfer.util.Operation;

/**
 *
 * @author Ari
 */
public class ClientController {

    private static ClientController instance;

    private ClientController() {
    }

    public static ClientController getInstance() {
        if (instance == null) {
            instance = new ClientController();
        }
        return instance;
    }

    public Agent login(Agent agent) throws Exception {
        return (Agent) sendRequest(Operation.LOGIN, agent);
    }

    public void logout(Agent ulogovani) throws Exception {
        sendRequest(Operation.LOGOUT, ulogovani);
    }

    public void addNekretnina(Nekretnina nekretnina) throws Exception {
        sendRequest(Operation.ADD_NEKRETNINA, nekretnina);
    }

    public void addIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        sendRequest(Operation.ADD_IZNAJMLJIVANJE, iznajmljivanje);
    }
    
    public void addKlijent(Klijent klijent) throws Exception {
        sendRequest(Operation.ADD_KLIJENT, klijent);
    }

    public void deleteNekretnina(Nekretnina nekretnina) throws Exception {
        sendRequest(Operation.DELETE_NEKRETNINA, nekretnina);
    }

    public void deleteIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        sendRequest(Operation.DELETE_IZNAJMLJIVANJE, iznajmljivanje);
    }
    
    public void deleteKlijent(Klijent klijent) throws Exception {
        sendRequest(Operation.DELETE_KLIJENT, klijent);
    }

    public void updateNekretnina(Nekretnina nekretnina) throws Exception {
        sendRequest(Operation.UPDATE_NEKRETNINA, nekretnina);
    }

    public void updateIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        sendRequest(Operation.UPDATE_IZNAJMLJIVANJE, iznajmljivanje);
    }
    
    public void updateKlijent(Klijent klijent) throws Exception {
        sendRequest(Operation.UPDATE_KLIJENT, klijent);
    }

    public ArrayList<Nekretnina> getAllNekretnina() throws Exception {
        return (ArrayList<Nekretnina>) sendRequest(Operation.GET_ALL_NEKRETNINA, null);
    }

    public ArrayList<Iznajmljivanje> getAllIznajmljivanje() throws Exception {
        return (ArrayList<Iznajmljivanje>) sendRequest(Operation.GET_ALL_IZNAJMLJIVANJE, null);
    }

    public ArrayList<TipNekretnine> getAllTipNekretnine() throws Exception {
        return (ArrayList<TipNekretnine>) sendRequest(Operation.GET_ALL_TIP_NEKRETNINE, null);
    }

    public ArrayList<Usluga> getAllUsluga() throws Exception {
        return (ArrayList<Usluga>) sendRequest(Operation.GET_ALL_USLUGA, null);
    }

    public ArrayList<StavkaIznajmljivanja> getAllStavkaIznajmljivanja() throws Exception {
        return (ArrayList<StavkaIznajmljivanja>) sendRequest(Operation.GET_ALL_STAVKA_IZNAJMLJIVANJA, null);
    }
    
    public ArrayList<Klijent> getAllKlijent() throws Exception {
        return (ArrayList<Klijent>) sendRequest(Operation.GET_ALL_KLIJENT, null);
    }

    private Object sendRequest(int operation, Object data) throws Exception {
        Request request = new Request(operation, data);

        ObjectOutputStream out = new ObjectOutputStream(Session.getInstance().getSocket().getOutputStream());
        out.writeObject(request);

        ObjectInputStream in = new ObjectInputStream(Session.getInstance().getSocket().getInputStream());
        Response response = (Response) in.readObject();

        if (response.getResponseStatus().equals(ResponseStatus.Error)) {
            throw response.getException();
        } else {
            return response.getData();
        }

    }

}
