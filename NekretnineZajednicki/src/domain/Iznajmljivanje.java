/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package domain;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author Ari
 */
public class Iznajmljivanje extends AbstractDomainObject {

    private Long iznajmljivanjeID;
    private Date datumOd;
    private Date datumDo;
    private int brojDana;
    private double ukupanIznos;
    private Nekretnina nekretnina;
    private Klijent klijent;
    private Agent agent;
    private ArrayList<StavkaIznajmljivanja> stavkeIznajmljivanja;

    public Iznajmljivanje(Long iznajmljivanjeID, Date datumOd, Date datumDo, int brojDana, double ukupanIznos, Nekretnina nekretnina, Klijent klijent, Agent agent, ArrayList<StavkaIznajmljivanja> stavkeIznajmljivanja) {
        this.iznajmljivanjeID = iznajmljivanjeID;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.brojDana = brojDana;
        this.ukupanIznos = ukupanIznos;
        this.nekretnina = nekretnina;
        this.klijent = klijent;
        this.agent = agent;
        this.stavkeIznajmljivanja = stavkeIznajmljivanja;
    }

    public Iznajmljivanje() {
    }

    @Override
    public String nazivTabele() {
        return " Iznajmljivanje ";
    }

    @Override
    public String alijas() {
        return " i ";
    }

    @Override
    public String join() {
        return " JOIN NEKRETNINA N ON (I.NEKRETNINAID = N.NEKRETNINAID)\n"
                + "JOIN TIPNEKRETNINE TN ON (TN.TIPNEKRETNINEID = N.TIPNEKRETNINEID)\n"
                + "JOIN KLIJENT K ON (K.KLIJENTID = I.KLIJENTID)\n"
                + "JOIN AGENT A ON (A.AGENTID = I.AGENTID) ";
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

            lista.add(i);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (datumOd, datumDo, brojDana, ukupanIznos, nekretninaID, klijentID, agentID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + new java.sql.Date(datumOd.getTime()) + "', "
                + "'" + new java.sql.Date(datumDo.getTime()) + "', "
                + " " + brojDana + ", " + ukupanIznos + ", " + nekretnina.getNekretninaID()
                + ", " + klijent.getKlijentID() + ", " + agent.getAgentID();
    }

    @Override
    public String vrednostiZaUpdate() {
        return " datumOd = '" + new java.sql.Date(datumOd.getTime()) + "', "
                + "datumDo = '" + new java.sql.Date(datumDo.getTime()) + "', "
                + "brojDana = " + brojDana + ", "
                + "ukupanIznos = " + ukupanIznos + " ";
    }

    @Override
    public String uslov() {
        return " iznajmljivanjeID = " + iznajmljivanjeID;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public Long getIznajmljivanjeID() {
        return iznajmljivanjeID;
    }

    public void setIznajmljivanjeID(Long iznajmljivanjeID) {
        this.iznajmljivanjeID = iznajmljivanjeID;
    }

    public Date getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(Date datumOd) {
        this.datumOd = datumOd;
    }

    public Date getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(Date datumDo) {
        this.datumDo = datumDo;
    }

    public int getBrojDana() {
        return brojDana;
    }

    public void setBrojDana(int brojDana) {
        this.brojDana = brojDana;
    }

    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Nekretnina getNekretnina() {
        return nekretnina;
    }

    public void setNekretnina(Nekretnina nekretnina) {
        this.nekretnina = nekretnina;
    }

    public Klijent getKlijent() {
        return klijent;
    }

    public void setKlijent(Klijent klijent) {
        this.klijent = klijent;
    }

    public Agent getAgent() {
        return agent;
    }

    public void setAgent(Agent agent) {
        this.agent = agent;
    }

    public ArrayList<StavkaIznajmljivanja> getStavkeIznajmljivanja() {
        return stavkeIznajmljivanja;
    }

    public void setStavkeIznajmljivanja(ArrayList<StavkaIznajmljivanja> stavkeIznajmljivanja) {
        this.stavkeIznajmljivanja = stavkeIznajmljivanja;
    }

}
