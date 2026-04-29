package ma.tp.collections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class Bibliotheque {
    public static void main(String[] args) {

        ArrayList<Livre> livres = new ArrayList<>();
        livres.add(new Livre("001", "Java Avancé", "Dupont", 2020));
        livres.add(new Livre("002", "Python Pro", "Martin", 2019));
        livres.add(new Livre("003", "Algorithmique", "Bernard", 2021));
        livres.add(new Livre("004", "Base de données", "Durand", 2018));

        HashSet<String> categories = new HashSet<>();
        categories.add("Informatique");
        categories.add("Mathématiques");
        categories.add("Informatique"); 
        categories.add("Sciences");

        System.out.println("=== Catégories ===");
        for (String c : categories) {
            System.out.println(c);
        }

        HashMap<String, String> emprunts = new HashMap<>();
        emprunts.put("Ali", "Java Avancé");
        emprunts.put("Sara", "Python Pro");

        System.out.println("\n=== Emprunts ===");
        for (var e : emprunts.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }

        String recherche = "Algorithmique";
        System.out.println("\n=== Recherche: " + recherche + " ===");
        for (Livre l : livres) {
            if (l.getTitre().equals(recherche)) {
                System.out.println("Trouvé: " + l);
            }
        }

        livres.removeIf(l -> l.getIsbn().equals("002"));
        System.out.println("\n=== Après suppression isbn=002 ===");

        for (Livre l : livres) {
            System.out.println(l);
        }

        System.out.println("\n=== Rapport Final ===");
        System.out.println("Nombre de livres: " + livres.size());
        System.out.println("Nombre de catégories: " + categories.size());
        System.out.println("Nombre d'emprunts: " + emprunts.size());
    }
}