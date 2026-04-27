package partie4;
import java.util.*;
public class TestNotes {
 public static void main(String[] args) {
		 HashMap<String,Double>notes=new HashMap<>();
		 notes.put("Amina", 16.7);
		 notes.put("Ikram", 14.50);
		 notes.put("Hasna", 18.5);
		 notes.put("Saida", 17.9);
		 for(Map.Entry<String, Double>entry:notes.entrySet()) {
			 System.out.println(entry.getKey()+":"+entry.getValue());
		 }
		 System.out.println("La note de l' etudiante Hasna:"+notes.get("Hasna"));
		 notes.put("Ikram", 15.12);
		 
		 System.out.println("Les notes aprée modification:\n"+notes);
		 notes.remove("Amina");
		 System.out.println("\nLes notes aprée supression\n:"+notes);
		 double s=0;
		 for(double  N:notes.values()) {
			 s+=N;
		 }
		 double moy=s/notes.size();
		 System.out.println("\n La moyenne generale de la classe est:"+moy);
		 }
}
