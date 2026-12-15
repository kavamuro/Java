import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class FIleCreate {
    public static void main(String[] args) {

                String fileName = "Che.txt";
                String text = "One, two, three, four, five,\n" +
                        "Once I caught a fish alive,\n" +
                        "Six, seven, eight, nine, ten,\n" +
                        "Then I let go again.\n\n" +
                        "Why did you let it go?\n" +
                        "Because it bit my finger so.\n" +
                        "Which finger did it bite?\n" +
                        "This little finger on the right";

                try {
                    File f = new File(fileName);
                    if (f.createNewFile()) {
                        System.out.println("Siker: " + f.getName());
                    } else {
                        System.out.println("A fájl már létezik, felülírás következik.");
                    }

                    FileWriter myWriter = new FileWriter(fileName);
                    myWriter.write(text);
                    myWriter.close();
                    System.out.println("Írás sikeres.");

                } catch (IOException e) {
                    System.out.println("Hiba történt: " + e.getMessage());
                }
            }
        }
