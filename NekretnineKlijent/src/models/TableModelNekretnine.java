/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;

import controller.ClientController;
import domain.Nekretnina;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Ari
 */
public class TableModelNekretnine extends AbstractTableModel implements Runnable {

    private ArrayList<Nekretnina> lista;
    private String[] kolone = {"ID", "Naziv", "Adresa", "Kvadratura", "Cena po danu", "Tip nekretnine"};
    private String parametar = "";

    public TableModelNekretnine() {
        try {
            lista = ClientController.getInstance().getAllNekretnina();
        } catch (Exception ex) {
            Logger.getLogger(TableModelNekretnine.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public String getColumnName(int i) {
        return kolone[i];
    }

    @Override
    public Object getValueAt(int row, int column) {
        Nekretnina n = lista.get(row);

        switch (column) {
            case 0:
                return n.getNekretninaID();
            case 1:
                return n.getNaziv();
            case 2:
                return n.getAdresa();
            case 3:
                return n.getKvadratura() + "m²";
            case 4:
                return n.getCenaPoDanu() + "€";
            case 5:
                return n.getTipNekretnine();

            default:
                return null;
        }
    }

    public Nekretnina getSelectedNekretnina(int row) {
        return lista.get(row);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(10000);
                refreshTable();
            }
        } catch (InterruptedException ex) {
            Logger.getLogger(TableModelNekretnine.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void setParametar(String parametar) {
        this.parametar = parametar;
        refreshTable();
    }

    public void refreshTable() {
        try {
            lista = ClientController.getInstance().getAllNekretnina();
            if (!parametar.equals("")) {
                ArrayList<Nekretnina> novaLista = new ArrayList<>();
                for (Nekretnina n : lista) {
                    if (n.getNaziv().toLowerCase().contains(parametar.toLowerCase())) {
                        novaLista.add(n);
                    }
                }
                lista = novaLista;
            }

            fireTableDataChanged();

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

}
