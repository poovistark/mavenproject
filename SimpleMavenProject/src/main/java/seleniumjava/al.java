package seleniumjava;

import java.util.Set;
import java.util.TreeSet;

public class al {

	public static void sample(){
		Set<String> al = new TreeSet<String>();
		al.add("Ravi");
		al.add("Vijay");
		al.add("Ravi");
		al.add("Ajay");
		al.add("Bhoomi");
		System.out.print(al);
	}
}