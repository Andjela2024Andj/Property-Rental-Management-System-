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
public class Nekretnina extends AbstractDomainObject {

    private Long nekretninaID;
    private String naziv;
    private String adresa;
    private double kvadratura;
    private double cenaPoDanu;
    private TipNekretnine tipNekretnine;

    @Override
    public String toString() {
        return naziv + " (Cena po danu: " + cenaPoDanu + "€, Kvadratura: " + kvadratura + ", "
                + "Tip: " + tipNekretnine + ")";
    }

    public Nekretnina(Long nekretninaID, String naziv, String adresa, double kvadratura, double cenaPoDanu, TipNekretnine tipNekretnine) {
        this.nekretninaID = nekretninaID;
        this.naziv = naziv;
        this.adresa = adresa;
        this.kvadratura = kvadratura;
        this.cenaPoDanu = cenaPoDanu;
        this.tipNekretnine = tipNekretnine;
    }

    public Nekretnina() {
    }

    @Override
    public String nazivTabele() {
        return " Nekretnina ";
    }

    @Override
    public String alijas() {
        return " n ";
    }

    @Override
    public String join() {
        return " JOIN TIPNEKRETNINE TN ON (TN.TIPNEKRETNINEID = N.TIPNEKRETNINEID) ";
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

            lista.add(n);
        }

        rs.close();
        return lista;
    }

    @Override
    public String koloneZaInsert() {
        return " (naziv, adresa, kvadratura, cenaPoDanu, TipNekretnineID) ";
    }

    @Override
    public String vrednostiZaInsert() {
        return "'" + naziv + "', '" + adresa + "', "
                + " " + kvadratura + ", " + cenaPoDanu + ", " + tipNekretnine.getTipNekretnineID();
    }

    @Override
    public String vrednostiZaUpdate() {
        return " cenaPoDanu = " + cenaPoDanu + " ";
    }

    @Override
    public String uslov() {
        return " nekretninaID = " + nekretninaID;
    }

    @Override
    public String uslovZaSelect() {
        return "";
    }

    public Long getNekretninaID() {
        return nekretninaID;
    }

    public void setNekretninaID(Long nekretninaID) {
        this.nekretninaID = nekretninaID;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getAdresa() {
        return adresa;
    }

    public void setAdresa(String adresa) {
        this.adresa = adresa;
    }

    public double getKvadratura() {
        return kvadratura;
    }

    public void setKvadratura(double kvadratura) {
        this.kvadratura = kvadratura;
    }

    public double getCenaPoDanu() {
        return cenaPoDanu;
    }

    public void setCenaPoDanu(double cenaPoDanu) {
        this.cenaPoDanu = cenaPoDanu;
    }

    public TipNekretnine getTipNekretnine() {
        return tipNekretnine;
    }

    public void setTipNekretnine(TipNekretnine tipNekretnine) {
        this.tipNekretnine = tipNekretnine;
    }

}
