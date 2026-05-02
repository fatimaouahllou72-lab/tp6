import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
public class GestionEtudiant {

	public static void main(String[] args) {
		
		ArrayList<Etudiant> liste = new ArrayList<>();	
		liste.add(new Etudiant(1, "fatima", 16.5));
        liste.add(new Etudiant(2, "youssef", 17.75));
        liste.add(new Etudiant(3, "alaa", 13.5));
        liste.add(new Etudiant(4, "anoir", 13.0));
        liste.add(new Etudiant(5, "iman", 19.5));
        
        System.out.println("----- Affichage de la liste -----");
        for (Etudiant e : liste) {
            System.out.println(e);
        }
        System.out.println("\n----- Recherche de fatima -----");
        String nomRecherche = "fatima";
        for (Etudiant e : liste) {
        	if (e.nom.equals(nomRecherche)) {
        		System.out.println("Trouve: " + e);
           }
        }
          liste.removeIf(e -> e.id == 3 );
          System.out.println("letudiant avec ID 3 a ete supprime.");
          System.out.println(" Nomber detudiant restants : " + liste.size());
          
          liste.sort(Comparator.comparingDouble(e -> e.moyenne));
          
          System.out.println("------Liste triee par moyenne------");
           for(Etudiant e : liste) {
        	   System.out.println(e);
           }
           Etudiant meilleur = Collections.max(liste, Comparator.comparingDouble(e -> e.moyenne));
           
           System.out.println("\n le meilleur étudiant (Collections.max) : " + meilleur);
	    }
	   }

        

	

