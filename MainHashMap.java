package ma.tp.collections;

import java.util.HashMap;
import java.util.Map;

public class MainHashMap {
    public static void main(String[] args) {

        HashMap<String, Double> notes = new HashMap<>();

        notes.put("Ali", 14.5);
        notes.put("Sara", 17.0);
        notes.put("Omar", 12.0);
        notes.put("Nadia", 15.5);

        System.out.println("=== Toutes les notes ===");
        for (Map.Entry<String, Double> e : notes.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }

        System.out.println("\n=== Note de Sara ===");
        System.out.println("Sara : " + notes.get("Sara"));

        notes.put("Omar", 16.0);
        System.out.println("\n=== Après modification Omar ===");
        System.out.println("Omar : " + notes.get("Omar"));

        notes.remove("Ali");
        System.out.println("\n=== Après suppression Ali ===");
        for (Map.Entry<String, Double> e : notes.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }

        double somme = 0;
        for (double note : notes.values()) {
            somme += note;
        }
        double moyenne = somme / notes.size();
        System.out.println("\n=== Moyenne générale ===");
        System.out.println(Math.round(moyenne * 100.0) / 100.0);
    }
}