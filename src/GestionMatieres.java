
import java.util.HashSet;
import java.util.TreeSet;
public class GestionMatieres {

	public static void main(String[] args) {
		
		HashSet<String> matieres = new HashSet<>();
		
		matieres.add("java");
		matieres.add("PHP");
		matieres.add("Python");
		matieres.add("java");
		matieres.add("HTML");
		
		System.out.println("----verification des doublons----");
		System.out.println("nomber total de la matieres est :" + matieres.size());
		
		System.out.println("\n---- la liste de matieres -----" );
		for (String m : matieres) {
            System.out.println(m);
		}
		TreeSet<String> matieresTriees = new TreeSet<>(matieres);
		
		System.out.println("\n----liste de matieres dans order alphabetique-----");
		 for (String m : matieresTriees) {
			 System.out.println(m);
		 }
	 }
  }

