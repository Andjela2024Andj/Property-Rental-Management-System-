/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author Ari
 */
public class TipNekretnine extends AbstractDomainObject {

    private Long tipNekretnineID;
    private String naziv;

    @Override
    public String toString() {
        return naziv;
    }

    public TipNekretnine(Long tipNekretnineID, String naziv) {
        this.tipNekretnineID = tipNekretnineID;
        this.naziv = naziv;
    }

    public TipNekretnine() {
    }

    @Override
    public String nazivTabele() {
        return " TipNekretnine ";
    }

    @Override
    public String alijas() {
        return " tn ";
    }

    @Override
    public String join() {
        return "";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            TipNekretnine tn = new TipNekretnine(rs.getLong("TipNekretnineID"),
                    rs.getString("Naziv"));

            lista.add(tn);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (Naziv) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "' ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return " Naziv = '" + naziv + "' ";
    }

    @Override
    public String uslov() {
        return " tipNekretnineID = " + tipNekretnineID;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public Long getTipNekretnineID() {
        return tipNekretnineID;
    }

    public void setTipNekretnineID(Long tipNekretnineID) {
        this.tipNekretnineID = tipNekretnineID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

}
