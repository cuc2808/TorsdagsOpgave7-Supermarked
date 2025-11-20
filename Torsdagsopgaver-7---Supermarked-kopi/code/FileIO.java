package supermarked.robot;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class FileIO {

    static Path rootDir = Paths.get(".");

    public static String findFirstFile(String fileName) {
        try (var paths = Files.walk(rootDir)) {
            return paths
                    .filter(Files::isRegularFile)
                    .filter(p -> p.getFileName().toString().equals(fileName))
                    .findFirst()
                    .map(Path::toString)
                    .orElse(null);
        } catch (IOException e) {
            System.out.println("Error");
            return "";
        }
    }

    public void indlæsVarer(){
        String filePath = findFirstFile("varer.csv");
        if (filePath == null) {
            throw new RuntimeException("Filen varer.csv blev ikke fundet.");
        }

        File file = new File(filePath);

        try (Scanner scannerF = new Scanner(file)) {
            scannerF.nextLine(); // spring header over

            while (scannerF.hasNextLine()) {
                String line = scannerF.nextLine();
                String[] f = line.split(";");

                long id = Long.parseLong(f[0]);
                String navn = f[1];
                String prisDato = f[2];
                double pris = Double.parseDouble(f[3]);
                boolean isBudgetBrand = Boolean.parseBoolean(f[4]);
                float mængde = Float.parseFloat(f[5]);
                String type = f[6];
                boolean erVejet = Boolean.parseBoolean(f[7]);
                boolean erØko = Boolean.parseBoolean(f[8]);
                boolean påLager = Boolean.parseBoolean(f[9]);

                Vare nyVare = new Vare(id, navn, prisDato, pris,
                        isBudgetBrand, mængde, type, erVejet, erØko, påLager);

                Vare.alleVarer.add(nyVare);
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public void indlæsTilbudsVarer(){
        String filePath = findFirstFile("tilbud.csv");
        if (filePath == null) {
            throw new RuntimeException("Filen varer.csv blev ikke fundet.");
        }

        File file = new File(filePath);

        try (Scanner scannerF = new Scanner(file)) {
            scannerF.nextLine(); // spring header over

            while (scannerF.hasNextLine()) {
                String line = scannerF.nextLine();
                String[] f = line.split(";");

                long id = Long.parseLong(f[0]);
                String navn = f[1];
                String prisDato = f[2];
                double pris = Double.parseDouble(f[3]);
                boolean isBudgetBrand = Boolean.parseBoolean(f[4]);
                float mængde = Float.parseFloat(f[5]);
                String type = f[6];
                boolean erVejet = Boolean.parseBoolean(f[7]);
                boolean erØko = Boolean.parseBoolean(f[8]);
                boolean påLager = Boolean.parseBoolean(f[9]);

                TilbudsVare nyVare = new TilbudsVare(id, navn, prisDato, pris,
                        isBudgetBrand, mængde, type, erVejet, erØko, påLager);

                TilbudsVare.alleTilbud.add(nyVare);
            }

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    }

