package partie3;
import java.util.*;
public class TestMatiers {
public static void main(String[] args) {
     HashSet<String>MA=new HashSet<>();
     MA.add("culture");
     MA.add("math");
     MA.add("chimie organique");
     MA.add("math");
     System.out.println("Les matiers sans deublons sont:"+ MA);
	
	
	  TreeSet<String>Ts= new TreeSet<>(MA);
	  System.out.println("Les matiers trieé :");
	  for(String M:Ts) {
		  System.out.println(M);
	}
	 
}}

