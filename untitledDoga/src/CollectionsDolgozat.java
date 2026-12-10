import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CollectionsDolgozat {

    public static void main(String[] args) {

        List<String> bevasarloLista = new ArrayList<>();

        bevasarloLista.addAll(Arrays.asList("Liszt", "Cukor", "Tojás", "Vaj"));

        System.out.println(bevasarloLista);

        hozzaadTermek(bevasarloLista, "Tej");
        hozzaadTermek(bevasarloLista, "Dió");
        hozzaadTermek(bevasarloLista, "Fahéj");
        System.out.println(bevasarloLista);
        torolTermek(bevasarloLista, "Vaj");
        System.out.println(bevasarloLista);

        Map<String, Integer> sutemenyRecept = new HashMap<>();
        sutemenyRecept.put("Liszt", 500);
        sutemenyRecept.put("Cukor", 200);
        sutemenyRecept.put("Vaj", 250);
        System.out.println(sutemenyRecept);

        System.out.println("Cukor mennyisége: " + hozzavaloMennyisege(sutemenyRecept, "Cukor"));
        System.out.println(hozzavaloMennyisege(sutemenyRecept, "Tej"));

        ujHozzavalo(sutemenyRecept, "Tojás", 4);
        torolHozzavalot(sutemenyRecept, "Vaj");

        try {
            torolHozzavalot(sutemenyRecept, "Tej");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println(sutemenyRecept);
    }
    public static void hozzaadTermek(List<String> list, String product) {
        list.add(product);
    }

    public static void torolTermek(List<String> list, String product) {
        list.remove(product);
    }


    public static void ujHozzavalo(Map<String, Integer> ingredients, String ingredient, int amount) {
        ingredients.put(ingredient, amount);
    }

    public static String hozzavaloMennyisege(Map<String, Integer> ingredients, String ingredient) {
        if (ingredients.containsKey(ingredient)) {
            return String.valueOf(ingredients.get(ingredient));
        }
        return ingredient + " nem szerepel a receptben";
    }

    public static void torolHozzavalot(Map<String, Integer> ingredients, String ingredient) {
        if (!ingredients.containsKey(ingredient)) {
            throw new IllegalArgumentException("Nincs " + ingredient + " alapanyag a receptben");
        }
        ingredients.remove(ingredient);
    }

}