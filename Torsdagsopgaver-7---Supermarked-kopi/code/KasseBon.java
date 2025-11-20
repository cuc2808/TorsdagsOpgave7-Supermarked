package supermarked.robot;
import java.util.Collection;

public class KasseBon {
    public void printBon() {
        // Hent tilbudslisten direkte fra TilbudsVare
        Collection<TilbudsVare> tilbudsListe = TilbudsVare.alleTilbud;

        // Opret en instans af KasseApp
        KasseApp nyKasseÅbnet = new KasseApp();

        // Kalder printBon med tilbudslisten
        nyKasseÅbnet.printBon(tilbudsListe);
    }
}
