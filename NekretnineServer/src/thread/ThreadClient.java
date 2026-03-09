/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package thread;

import controller.ServerController;
import domain.Agent;
import domain.Iznajmljivanje;
import domain.Klijent;
import domain.Nekretnina;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import transfer.Request;
import transfer.Response;
import transfer.util.ResponseStatus;
import transfer.util.Operation;

/**
 *
 * @author Ari
 */
public class ThreadClient extends Thread {

    private Socket socket;

    ThreadClient(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            while (!socket.isClosed()) {
                // primiZahtev();
                ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
                Request request = (Request) in.readObject();
                // switch()
                Response response = handleRequest(request);
                // posaljiOdgovor();
                ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
                out.writeObject(response);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Response handleRequest(Request request) {
        Response response = new Response(null, null, ResponseStatus.Success);
        try {
            switch (request.getOperation()) {
                case Operation.ADD_IZNAJMLJIVANJE:
                    ServerController.getInstance().addIznajmljivanje((Iznajmljivanje) request.getData());
                    break;
                case Operation.ADD_NEKRETNINA:
                    ServerController.getInstance().addNekretnina((Nekretnina) request.getData());
                    break;
                case Operation.ADD_KLIJENT:
                    ServerController.getInstance().addKlijent((Klijent) request.getData());
                    break;
                case Operation.DELETE_IZNAJMLJIVANJE:
                    ServerController.getInstance().deleteIznajmljivanje((Iznajmljivanje) request.getData());
                    break;
                case Operation.DELETE_NEKRETNINA:
                    ServerController.getInstance().deleteNekretnina((Nekretnina) request.getData());
                    break;
                case Operation.DELETE_KLIJENT:
                    ServerController.getInstance().deleteKlijent((Klijent) request.getData());
                    break;
                case Operation.UPDATE_IZNAJMLJIVANJE:
                    ServerController.getInstance().updateIznajmljivanje((Iznajmljivanje) request.getData());
                    break;
                case Operation.UPDATE_NEKRETNINA:
                    ServerController.getInstance().updateNekretnina((Nekretnina) request.getData());
                    break;
                case Operation.UPDATE_KLIJENT:
                    ServerController.getInstance().updateKlijent((Klijent) request.getData());
                    break;
                case Operation.GET_ALL_IZNAJMLJIVANJE:
                    response.setData(ServerController.getInstance().getAllIznajmljivanje());
                    break;
                case Operation.GET_ALL_NEKRETNINA:
                    response.setData(ServerController.getInstance().getAllNekretnina());
                    break;
                case Operation.GET_ALL_STAVKA_IZNAJMLJIVANJA:
                    response.setData(ServerController.getInstance().getAllStavkaIznajmljivanja());
                    break;
                case Operation.GET_ALL_TIP_NEKRETNINE:
                    response.setData(ServerController.getInstance().getAllTipNekretnine());
                    break;
                case Operation.GET_ALL_USLUGA:
                    response.setData(ServerController.getInstance().getAllUsluga());
                    break;
                case Operation.GET_ALL_KLIJENT:
                    response.setData(ServerController.getInstance().getAllKlijent());
                    break;
                case Operation.LOGIN:
                    Agent agent = (Agent) request.getData();
                    Agent a = ServerController.getInstance().login(agent);
                    response.setData(a);
                    break;
                case Operation.LOGOUT:
                    Agent ulogovani = (Agent) request.getData();
                    ServerController.getInstance().logout(ulogovani);
                    break;
                default:
                    return null;
            }
        } catch (Exception ex) {
            response.setResponseStatus(ResponseStatus.Error);
            response.setException(ex);
        }
        return response;
    }

}
