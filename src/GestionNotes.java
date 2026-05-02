
import java.util.HashMap;
import java.util.Map;
public class GestionNotes {

	public static void main(String[] args) {
		HashMap<String, Double> notesEtudiants = new HashMap<>();
		 notesEtudiants.put("fatima", 16.5);
		 notesEtudiants.put("youssef", 14.0);
		 notesEtudiants.put("ali", 13.5);
		 notesEtudiants.put("nora", 18.75);
		 notesEtudiants.put("iman", 15.5);
		 
		 System.out.println("-----liste des note----");
		 
		   for(Double n : notesEtudiants.values()) {
			   System.out.println(n);
			   
		     }
		   System.out.println("Note de ali :"+ notesEtudiants.get("ali"));
		   
		   notesEtudiants.replace("youssef", 15.75);
		   
		      notesEtudiants.remove("nora");
		      System.out.println(notesEtudiants);
		      
		      double somme = 0;
		      for (double n : notesEtudiants.values()) {
		    	  somme = somme + n;
		        }
		      double moyenneGenerale = somme / notesEtudiants.size();
		      
		       System.out.println("---- resultat final----");
		       System.out.println("le nomber d etudiants :" + notesEtudiants.size());
		       System.out.println("la moyenne generale de la classe est :" + moyenneGenerale);
		      

	}

}
