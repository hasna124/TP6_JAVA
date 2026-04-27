package partie6;

public class Livre {
protected String ISBN;
protected String Titre;
protected  String Auteur;
protected int Année;
public Livre(String ISBN,String Titre,String Auteur,int Année) {
	this.ISBN=ISBN;
	this.Titre=Titre;
	this.Auteur=Auteur;
	this.Année=Année;
}
public String toString() {
	   return "ISBN :"+ISBN+", Titre :"+Titre+",Auteur: "+Auteur+",Année:"+Année+"\n" ;
}
}
