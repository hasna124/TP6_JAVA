package partie2;

public class Client {
   protected int numero;
   protected String Nom;
   
   public Client( int numero,String Nom) {
	   this.numero=numero;
	   this.Nom=Nom;
   }
   public String toString() {
	   return "numero:"+numero+", Nom :"+Nom+ "\n" ;
   }
}
