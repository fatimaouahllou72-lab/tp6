
import java.util.LinkedList;
public class GestionBanque {

	public static void main(String[] args) {
		
	 LinkedList<Client> fileAttente = new LinkedList<>();
	 
	 fileAttente.add(new Client(1,"mohamed"));
	 fileAttente.add(new Client(2,"omar"));
	 fileAttente.add(new Client(3,"sara"));
	 
	 System.out.println("----file dattent de client---");
	  for(Client c: fileAttente) {
		  System.out.println(c);
	   }
	  
	  System.out.println(fileAttente.remove(0));
	  System.out.println("\n-----Liste apres avoir servi le premier client-----");
	  
	  for(Client c: fileAttente) {
		  System.out.println(c);
		  
	    }
	  System.out.println("\n---- Ajout de nora a la fin");
	  
	  fileAttente.add(new Client(4, "nora"));
	  for (Client c : fileAttente) {
		  System.out.println(c);
	    } 
	  System.out.println("----\n Le prochain client a  servir-----");
        Client prochain	 = fileAttente.peek();
        
        if(prochain != null) {
        	System.out.println("le client qui attend en tete est :" + prochain);
        } else {
        	System.out.println("la file est vide");
        }
	  
	   }
	 }

  
