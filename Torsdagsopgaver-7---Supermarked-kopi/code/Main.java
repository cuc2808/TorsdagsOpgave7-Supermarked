package supermarked.robot;

public class Main {

    public static void main(String[] args) {
        FileIO file = new FileIO();
        file.indlæsVarer();
        file.indlæsTilbudsVarer();


        KasseApp nyKasseÅbnet = new KasseApp();

        nyKasseÅbnet.scanVare();

        nyKasseÅbnet.printBon();

//        for (Vare vare : Vare.alleVarer) {
//            System.out.println(vare.toString());
//        }
//        System.out.println("NÆSTE TING");

//        Robot nyRobot = new Robot();

//        int i = 0;
//
//        for (Vare vare : nyRobot.fyldIKurv(Vare.alleVarer)) {
//            System.out.println(vare + "\n");
//            i++;
//        }
//        System.out.println(i);



    }
}
