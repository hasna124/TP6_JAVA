package partie2;
import java.util.*;
public class TestClient {
  public  static void main(String[]args) {
	   LinkedList<Client>C=new LinkedList<>();
	   C.add(new Client(1,"Hiba"));
	   C.add(new Client(2,"Sara"));
	   C.add(new Client(3,"Hasna"));
	System.out.println(C);  
	System.out.println(C.pollFirst());
	C.add(new Client(4,"Rachida"));
	System.out.println("La list aprés l'ajoute:"+C);
	
	System.out.println(C.peek());
  }
}
