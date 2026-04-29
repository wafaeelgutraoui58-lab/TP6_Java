package ma.tp.collections;

import java.util.ArrayList;
import java.util.Comparator;
public class Main {
    public static void main(String[] args) {
        ArrayList<Etudiant> etudiants = new ArrayList<>();

        etudiants.add(new Etudiant(1, "Ali", 14.5));
        etudiants.add(new Etudiant(2, "Sara", 17.0));
        etudiants.add(new Etudiant(3, "Omar", 12.0));
        etudiants.add(new Etudiant(4, "Nadia", 15.5));
        etudiants.add(new Etudiant(5, "Youssef", 11.0));

        System.out.println("=== Liste des étudiants ===");
        for (Etudiant e : etudiants) {
            System.out.println(e);
        }

        String recherche = "Omar";
        System.out.println("\n=== Recherche: " + recherche + " ===");
        for (Etudiant e : etudiants) {
            if (e.getNom().equals(recherche)) {
                System.out.println("Trouvé: " + e);
            }
        }

        int idSuppr = 3;
        etudiants.removeIf(e -> e.getId() == idSuppr);
        System.out.println("\n=== Après suppression id=" + idSuppr + " ===");
        for (Etudiant e : etudiants) {
            System.out.println(e);
        }

        etudiants.sort(Comparator.comparingDouble(Etudiant::getMoyenne));
        System.out.println("\n=== Triés par moyenne ===");
        for (Etudiant e : etudiants) {
            System.out.println(e);
        }

        Etudiant meilleur = etudiants.get(etudiants.size() - 1);
        System.out.println("\n=== Meilleure moyenne ===");
        System.out.println(meilleur);
    }
}
