package partie1;
import java.util.*;
import java.util.Collections;
public class  TestEtudiant{
public static void main(String[]args) {
	 ArrayList<Etudiant> listE = new ArrayList<>();
	 listE.add(new Etudiant(1,"Hasna",18.5));
	 listE.add(new Etudiant(2,"Amina",17.8));
	 listE.add(new Etudiant(3,"Asma",16.5));
	 listE.add(new Etudiant(4,"Ouahiba",19.8));
	 listE.add(new Etudiant(5,"Malika",16.8));
	 System.out.println(listE);
	 String nom="Hasna";
	 for(Etudiant E:listE) {
		 if(E.Nom.equalsIgnoreCase(nom)) {
			 System.out.println("le nom chercher est:"+E);
		 }
	 }
	int id=5;
	listE.removeIf(E->E.Id==id);
	
	
	 System.out.println("la liste apres la supression:\n"+listE);
	 
	 
	 Collections.sort(listE,Comparator.comparingDouble(E->E.Moyenne));
	 System.out.println("La liste aprés triage:\n"+listE);
	Etudiant ME=listE.get(0);
	for(Etudiant E:listE) {
		if(E.Moyenne>ME.Moyenne) {
			ME=E;
		}
	}
	System.out.println("Le meilleur moyenne est:"+ME);
}
}
