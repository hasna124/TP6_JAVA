package partie6;
import java.util.*;
public class TestLIvre {
public static void main(String[]args) {
	ArrayList<Livre>biblio=new ArrayList<>();
	biblio.add(new Livre("321","Antigone","jean Anouil",1944));
	biblio.add(new Livre("423","miserable","victor hugo",1862));
	biblio.add(new Livre("173","data sience","joel",2025));
	
	
	HashSet<String>catego=new  HashSet<>();
	catego.add("Sience");
	catego.add("roman");
	catego.add("litteraire");
	
	HashMap<String,String>emp=new HashMap<>();
	emp.put("Hasna", "Sience");
	Livre tr=null;
	String R="Antigone";
	for(Livre l:biblio) {
		if(l.Titre.equalsIgnoreCase(R)) {
		   tr=l;
		   break;
	}}
	 System.out.println( "\nLe livre chercher est:\n"+tr);
	 emp.remove("Antigone");
	 
	 System.out.println("\n Les livres disponibles:\n");
 for(Livre l: biblio) {
	 System.out.println( l);
 }
   System.out.println("Rapport final:");
   System.out.println("Le nombre de livres sont:"+biblio.size());
   System.out.println("Le nombre de categorie sont:"+catego.size());
   System.out.println("Le nombre d'empruntes sont:"+emp.size());

}}
