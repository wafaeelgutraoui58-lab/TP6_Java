package ma.tp.collections;

import java.util.TreeMap;

public class MainTreeMap {
    public static void main(String[] args) {

        TreeMap<Integer, String> etudiants = new TreeMap<>();

        etudiants.put(103, "Ali");
        etudiants.put(101, "Sara");
        etudiants.put(105, "Omar");
        etudiants.put(99, "Nadia");
        etudiants.put(110, "Youssef");

        System.out.println("=== Liste triée ===");
        for (var e : etudiants.entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }

        System.out.println("\n=== Premier étudiant ===");
        System.out.println(etudiants.firstKey() + " : " + etudiants.firstEntry().getValue());

        System.out.println("\n=== Dernier étudiant ===");
        System.out.println(etudiants.lastKey() + " : " + etudiants.lastEntry().getValue());

        System.out.println("\n=== Numéro > 100 ===");
        for (var e : etudiants.tailMap(101).entrySet()) {
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }
}