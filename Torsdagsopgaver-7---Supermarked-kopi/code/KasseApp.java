package supermarked.robot;

import java.sql.SQLOutput;
import java.util.*;



import supermarked.robot.Vare;

public class KasseApp {

    private final TreeMap<Vare, Integer> vareSorteret = new TreeMap<>();

    public TreeMap<Vare, Integer> scanVare() {

        Robot nyRobot = new Robot();
        Collection<Vare> varer = nyRobot.fyldIKurv(Vare.alleVarer);

        for (Vare v : varer) {
            vareSorteret.merge(v, 1, Integer::sum);
        }

        return vareSorteret;
    }

    public double totalPris(){
        double sum = 0;
        for (Map.Entry<Vare, Integer> entry : vareSorteret.entrySet()) {
            Vare v = entry.getKey();
            int antal = entry.getValue();
            double totalPris = v.getPris() * antal;

            sum = sum + totalPris;
        }
        return sum;
    }



   /* public double totalPris(){
    }

    public double pris(){

    }

    public double rabat(){

    }*/


    public void printBon(Collection<TilbudsVare> tilbudsListe) {
        System.out.println("============================================================");
        System.out.println("               TAK FORDI DU HANDLEDE I FØTÆSK");
        System.out.println("============================================================");

        double samletTotal = 0.0;

        for (Map.Entry<Vare, Integer> entry : vareSorteret.entrySet()) {
            Vare v = entry.getKey();
            int antal = entry.getValue();

            Optional<TilbudsVare> tilbud = tilbudsListe.stream()
                    .filter(t -> t.getId() == v.getId())
                    .findFirst();

            double pris = tilbud.map(TilbudsVare::getPris).orElse(v.getPris());
            double totalPris = pris * antal;
            samletTotal += totalPris;

            if (tilbud.isPresent()) {
                System.out.printf(" - %s - %d stk - %.2f kr (tilbud: %.2f kr/stk)%n",
                        v.getNavn(), antal, totalPris, pris);
            } else {
                System.out.printf(" - %s - %d stk - %.2f kr%n",
                        v.getNavn(), antal, totalPris);
            }
        }

        System.out.println("============================================================");
        System.out.printf("               TOTAL: %.2f kr.%n", samletTotal);
        System.out.println("               TAK FORDI DU HANDLEDE I FØTÆSK");
        System.out.println("============================================================");
    }

}

