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
public class StavkaIznajmljivanja extends AbstractDomainObject {

    private Iznajmljivanje iznajmljivanje;
    private int rb;
    private double cena;
    private Usluga usluga;

    public StavkaIznajmljivanja(Iznajmljivanje iznajmljivanje, int rb, double cena, Usluga usluga) {
        this.iznajmljivanje = iznajmljivanje;
        this.rb = rb;
        this.cena = cena;
        this.usluga = usluga;
    }

    public StavkaIznajmljivanja() {
    }

    @Override
    public String nazivTabele() {
        return " StavkaIznajmljivanja ";
    }

    @Override
    public String alijas() {
        return " si ";
    }

    @Override
    public String join() {
        return " JOIN IZNAJMLJIVANJE I ON (I.IZNAJMLJIVANJEID = SI.IZNAJMLJIVANJEID)\n"
                + "JOIN NEKRETNINA N ON (I.NEKRETNINAID = N.NEKRETNINAID)\n"
                + "JOIN TIPNEKRETNINE TN ON (TN.TIPNEKRETNINEID = N.TIPNEKRETNINEID)\n"
                + "JOIN KLIJENT K ON (K.KLIJENTID = I.KLIJENTID)\n"
                + "JOIN AGENT A ON (A.AGENTID = I.AGENTID)\n"
                + "JOIN USLUGA U ON (U.USLUGAID = SI.USLUGAID) ";
    }

    @Override
    public ArrayList<AbstractDomainObject> vratiListu(ResultSet rs) throws SQLException {
        ArrayList<AbstractDomainObject> lista = new ArrayList<>();

        while (rs.next()) {
            Agent a = new Agent(rs.getLong("Agentid"),
                    rs.getString("a.Ime"), rs.getString("a.Prezime"),
                    rs.getString("KorisnickoIme"), rs.getString("Lozinka"));

            Klijent k = new Klijent(rs.getLong("KlijentID"),
                    rs.getString("k.Ime"), rs.getString("k.Prezime"),
                    rs.getString("Email"), rs.getString("Telefon"));

            TipNekretnine tn = new TipNekretnine(rs.getLong("TipNekretnineID"),
                    rs.getString("tn.Naziv"));

            Nekretnina n = new Nekretnina(rs.getLong("nekretninaID"),
                    rs.getString("n.naziv"), rs.getString("adresa"),
                    rs.getDouble("kvadratura"), rs.getDouble("cenaPoDanu"), tn);

            Iznajmljivanje i = new Iznajmljivanje(rs.getLong("iznajmljivanjeID"),
                    rs.getDate("datumOd"), rs.getDate("datumDo"), rs.getInt("brojDana"),
                    rs.getDouble("ukupanIznos"), n, k, a, null);

            Usluga u = new Usluga(rs.getLong("uslugaID"), rs.getString("naziv"),
                    rs.getString("opis"), rs.getDouble("cena"), n);

            StavkaIznajmljivanja si = new StavkaIznajmljivanja(i, rs.getInt("rb"),
                    rs.getDouble("cena"), u);

            lista.add(si);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (iznajmljivanjeID, rb, cena, uslugaID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return " " + iznajmljivanje.getIznajmljivanjeID() + ", " + rb + ", "
                + " " + cena + ", " + usluga.getUslugaID() + " ";
    }

    @Override
    public String vrednostiZaUpdate() {
        return "";
    }

    @Override
    public String uslov() {
        return " iznajmljivanjeID = " + iznajmljivanje.getIznajmljivanjeID();
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public Iznajmljivanje getIznajmljivanje() {
        return iznajmljivanje;
    }

    public void setIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public Usluga getUsluga() {
        return usluga;
    }

    public void setUsluga(Usluga usluga) {
        this.usluga = usluga;
    }

}
