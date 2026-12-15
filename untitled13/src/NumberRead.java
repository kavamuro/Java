import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NumberRead {
    public static void main(String[] args) {
        List<Integer> szamok = new ArrayList<>();

        try {
            File file = new File("numbers.txt");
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
        } catch (NumberFormatException e) {
            System.out.println("Hibás számformátum a fájlban: " + e.getMessage());
        }
    }
}