package supermarked.robot;

public class Main {

    public static void main(String[] args) {
        FileIO file = new FileIO();
        file.indlæsVarer();
        file.indlæsTilbudsVarer();


        KasseApp nyKasseÅbnet = new KasseApp();

        nyKasseÅbnet.scanVare();

        nyKasseÅbnet.printBon(TilbudsVare.alleTilbud);
    }
}
