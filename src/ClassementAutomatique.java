
import java.util.TreeMap;
import java.util.Map;

public class ClassementAutomatique {

	public static void main(String[] args) {
		TreeMap<Integer,String> etudiantsMape = new TreeMap<>();
		
		etudiantsMape.put(100,"youssef");
		etudiantsMape.put(105,"fatima");
		etudiantsMape.put(60,"zineb");
		etudiantsMape.put(200,"anoir");
		etudiantsMape.put(70,"adnan");
  System.out.println("---- affichage la liste----");
   
  etudiantsMape .forEach((numero, nom) -> System.out.println(numero + " : " + nom)); 
  System.out.println("\n------ affiche le premier et le dernier-----");
  System.out.println("Premier :"+ etudiantsMape.firstEntry());
  System.out.println("Premier :"+ etudiantsMape.lastEntry());
  
  System.out.println("\n----etudiant avec numero supprieur a 100----");
  Map<Integer, String> superieurA100 = etudiantsMape.tailMap(100, false);
  superieurA100.forEach((numero, nom) -> {
	  System.out.println("Numéro: " + numero + " | Nom: " + nom);  
  });
	}

}
