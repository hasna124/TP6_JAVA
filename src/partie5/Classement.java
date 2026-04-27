package partie5;
import java.util.*;
public class Classement {
public static void main(String[]args){
	
	TreeMap<Integer,String>e=new TreeMap<>();
	  e.put(25, "IMAN");
	  e.put(12,"AMAL");
	  e.put(10, "FATIMA");
	  e.put(15, "KARIMA");
	  for(Map.Entry<Integer,String >entry:e.entrySet()) {
			 System.out.println(entry.getKey()+":"+entry.getValue());
		 }
	  System.out.println("\n Le premier etudiant est:"+e.firstEntry());
	  System.out.println("\n Le dernier etudiant est:"+e.lastEntry());
	  for(Map.Entry<Integer,String >entry:e.tailMap(101).entrySet()) {
			 System.out.println(entry.getKey()+":"+entry.getValue());
		 }
}
}
