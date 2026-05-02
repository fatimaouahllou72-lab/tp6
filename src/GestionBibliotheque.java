

import java.util.ArrayList; 
import java.util.HashSet;   
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.Map;

public class GestionBibliotheque {
    public static void main(String[] args) {
        
        
        List<Livre> listeLivres = new ArrayList<>();
        listeLivres.add(new Livre("111", "Java Programming", "Ahmed", 2020));
        listeLivres.add(new Livre("222", "Python Basics", "Fatima", 2021));
        listeLivres.add(new Livre("333", "Data Science", "Youssef", 2019));

    
        Set<String> categories = new HashSet<>();
        categories.add("Informatique");
        categories.add("Mathematiques");
        categories.add("Informatique");

      
        Map<String, String> emprunts = new HashMap<>();
        emprunts.put("Ali", "Java Programming");
        emprunts.put("Imane", "Python Basics");


        System.out.println("----- 4. Recherche de livre : Java Programming -----");
        for (Livre l : listeLivres) {
            if (l.titre.equals("Java Programming")) {
                System.out.println("Livre trouvé : " + l);
            }
        }

        listeLivres.removeIf(l -> l.isbn.equals("333"));
        System.out.println("\n----- 5. Suppression du livre avec ISBN 333 -----");


        System.out.println("\n----- 6. Liste des livres restants -----");
        for (Livre l : listeLivres) {
            System.out.println(l);
        }

     
        System.out.println("\n----- 7. Rapport Final -----");
        System.out.println("Nombre total de livres : " + listeLivres.size());
        System.out.println("Nombre de categories (sans doublons) : " + categories.size());
        System.out.println("Liste des emprunts (Etudiant=Livre) : " + emprunts);
    }
}

		

	


