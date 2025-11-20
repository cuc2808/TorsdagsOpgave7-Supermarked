package supermarked.robot;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

public class Vare implements Comparable<Vare> {
    private long id;
    private String navn;
    private String prisDato;
    private double pris;
    private boolean isBudgetBrand;
    private float mængde;
    private String type;
    private boolean erVejet;
    private boolean erØko;
    private boolean påLager;


    public static Collection<Vare> alleVarer = new ArrayList();


    public long getId() {
        return id;
    }

    public String getNavn() {
        return navn;
    }

    public String getPrisDato() {
        return prisDato;
    }

    public boolean isBudgetBrand() {
        return isBudgetBrand;
    }

    public float getMængde() {
        return mængde;
    }

    public String getType() {
        return type;
    }

    public boolean isErVejet() {
        return erVejet;
    }

    public boolean isErØko() {
        return erØko;
    }

    public boolean isPåLager() {
        return påLager;
    }

    public static Collection<Vare> getAlleVarer() {
        return alleVarer;
    }

    public Vare(long id, String navn, String prisDato, double pris,
                boolean isBudgetBrand, float mængde, String type,
                boolean erVejet, boolean erØko, boolean påLager)
    {
        this.id = id;
        this.navn = navn;
        this.prisDato = prisDato;
        this.pris = pris;
        this.isBudgetBrand = isBudgetBrand;
        this.mængde = mængde;
        this.type = type;
        this.erVejet = erVejet;
        this.erØko = erØko;
        this.påLager = påLager;
    }

    @Override
    public String toString() {
        return id + ";" + navn + ";" + prisDato + ";" + pris + ";" + isBudgetBrand + ";" + mængde + ";" + type + ";" + erVejet + ";" + erØko + ";" + påLager;
    }

    public double getPris() {
        return pris;
    }

    @Override
    public int compareTo(Vare o) {
        return Long.compare(this.id, o.id);
    }

    //public boolean påTilbud(){
    // if (yes)
        // return true
        // else
            //return false
    //}
}
