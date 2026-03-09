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
public class Usluga extends AbstractDomainObject {

    private Long uslugaID;
    private String naziv;
    private String opis;
    private double cena;
    private Nekretnina nekretnina;

    public Usluga(Long uslugaID, String naziv, String opis, double cena, Nekretnina nekretnina) {
        this.uslugaID = uslugaID;
        this.naziv = naziv;
        this.opis = opis;
        this.cena = cena;
        this.nekretnina = nekretnina;
    }

    public Usluga() {
    }

    @Override
    public String nazivTabele() {
        return " Usluga ";
    }

    @Override
    public String alijas() {
        return " u ";
    }

    @Override
    public String join() {
        return " JOIN NEKRETNINA N ON (U.NEKRETNINAID = N.NEKRETNINAID)\n"
                + "JOIN TIPNEKRETNINE TN ON (TN.TIPNEKRETNINEID = N.TIPNEKRETNINEID)";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            TipNekretnine tn = new TipNekretnine(rs.getLong("TipNekretnineID"),
                    rs.getString("tn.Naziv"));

            Nekretnina n = new Nekretnina(rs.getLong("nekretninaID"),
                    rs.getString("n.naziv"), rs.getString("adresa"),
                    rs.getDouble("kvadratura"), rs.getDouble("cenaPoDanu"), tn);

            Usluga u = new Usluga(rs.getLong("uslugaID"), rs.getString("naziv"),
                    rs.getString("opis"), rs.getDouble("cena"), n);

            lista.add(u);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (naziv, opis, cena, nekretninaID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "', '" + opis + "', "
                + " " + cena + ", " + nekretnina.getNekretninaID() + " ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return " cena = " + cena + " ";
    }

    @Override
    public String uslov() {
        return " uslugaID = " + uslugaID;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public Long getUslugaID() {
        return uslugaID;
    }

    public void setUslugaID(Long uslugaID) {
        this.uslugaID = uslugaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public Nekretnina getNekretnina() {
        return nekretnina;
    }

    public void setNekretnina(Nekretnina nekretnina) {
        this.nekretnina = nekretnina;
    }

}
