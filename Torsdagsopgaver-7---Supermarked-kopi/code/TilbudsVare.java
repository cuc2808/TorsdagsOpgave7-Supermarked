package supermarked.robot;

import java.util.ArrayList;
import java.util.Collection;

public class TilbudsVare implements Comparable<supermarked.robot.TilbudsVare> {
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


        public static Collection<TilbudsVare> alleTilbud = new ArrayList();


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

        public static Collection<TilbudsVare> getAlleTilbud() {
            return alleTilbud;
        }

        public TilbudsVare(long id, String navn, String prisDato, double pris,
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

        public double getPris() {
            return pris;
        }

        @Override
        public int compareTo(TilbudsVare o) {
            return Long.compare(this.id, o.id);
        }
}

