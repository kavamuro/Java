import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Counting {
    public static void main(String[] args) {
        List<Integer> szamok = new ArrayList<>();

        try {
            File file = new File("szamok.txt");
            Scanner sc = new Scanner(file);

            while (sc.hasNextLine()) {
                String sor = sc.nextLine();
                String[] darabok = sor.split(",");

                for (String darab : darabok) {
                    String tisztaSzam = darab.trim();

                    if (!tisztaSzam.isEmpty()) {
                        szamok.add(Integer.parseInt(tisztaSzam));
                    }
                }
            }
            sc.close();

            System.out.println("A beolvasott számok: " + szamok);

        } catch (FileNotFoundException e) {
            System.out.println("A fájl nem található: " + e.getMessage());
            return;
        } catch (NumberFormatException e) {
            System.out.println("Hibás számformátum a fájlban: " + e.getMessage());
            return;
        }

        int osszes = 0;
        for (int adat : szamok) {
            if (adat != -1) {
                osszes += adat;
            }
        }
        System.out.println("2. feladat");
        System.out.println("Összesen " + osszes + " kerékpárost számoltak.");

        System.out.println("3. feladat");
        System.out.println("Óránkénti mérések:");
        for (int ora = 0; ora < 4; ora++) {
            int orankentiOsszeg = 0;
            for (int negyedora = 0; negyedora < 4; negyedora++) {
                int adat = szamok.get(ora * 4 + negyedora);
                if (adat != -1) {
                    orankentiOsszeg += adat;
                }
            }
            System.out.println((6 + ora) + " órától " + orankentiOsszeg + " kerékpáros");
        }

        int maxErtek = szamok.get(0);
        int maxIndex = 0;
        for (int i = 1; i < szamok.size(); i++) {
            if (szamok.get(i) > maxErtek) {
                maxErtek = szamok.get(i);
                maxIndex = i;
            }
        }

        int elteltPercek = (maxIndex + 1) * 15;
        int ora = 6 + elteltPercek / 60;
        int perc = elteltPercek % 60;

        System.out.println("4. feladat");
        System.out.printf("Az áthaladók maximális száma: %d; a rögzítés időpontja: %d:%02d.%n",
                maxErtek, ora, perc);
    }
}