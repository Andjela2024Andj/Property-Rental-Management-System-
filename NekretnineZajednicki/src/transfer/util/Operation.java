/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package transfer.util;

/**
 *
 * @author Ari
 */
public interface Operation {

    public static final int LOGIN = 0;
    public static final int LOGOUT = 1;

    public static final int ADD_KLIJENT = 2;
    public static final int DELETE_KLIJENT = 3;
    public static final int UPDATE_KLIJENT = 4;
    public static final int GET_ALL_KLIJENT = 5;
    
    public static final int ADD_NEKRETNINA = 6;
    public static final int DELETE_NEKRETNINA = 7;
    public static final int UPDATE_NEKRETNINA = 8;
    public static final int GET_ALL_NEKRETNINA = 9;

    public static final int ADD_IZNAJMLJIVANJE = 10;
    public static final int DELETE_IZNAJMLJIVANJE = 11;
    public static final int UPDATE_IZNAJMLJIVANJE = 12;
    public static final int GET_ALL_IZNAJMLJIVANJE = 13;

    public static final int GET_ALL_STAVKA_IZNAJMLJIVANJA = 14;

    public static final int GET_ALL_USLUGA = 15;

    public static final int GET_ALL_TIP_NEKRETNINE = 16;

}
