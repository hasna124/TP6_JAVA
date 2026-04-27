package partie1; 
public class Etudiant {
	protected int Id;
	protected String  Nom;
	protected double Moyenne;
	
 public Etudiant(int Id,String  Nom,double Moyenne) {
	 this.Id=Id;
	 this.Nom=Nom;
	 this.Moyenne=Moyenne;
 }
 public String toString() {
	return Id+ "_" + Nom + "- moyenne" + Moyenne + "\n" ;
 }
 
   
}
