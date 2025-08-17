package TestList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestList {
	
	public static void main(String[] args) {
		
		List<String> li= new ArrayList<>();
		li.add("Apple");
		li.add("Mango");
		li.add("Papaya");
		System.out.println(li);
		
		// to find the length of list
		int a = li.size();
		System.out.println(a);
		
		//to add value in between
		li.add(1, "kiwi");//k in kiwi is small k not capital K
		System.out.println(li);
		
		//to replace a particular string
		li.set(2, "Dudhiya Maalda");
		System.out.println(li);
		
		//to remove value from a particular index
		li.remove(0);
		System.out.println(li);
		
		//to find the index position of a particular value
		int p = li.indexOf("Kiwi");//Will return -1 as Kiwi is not in list but kiwi is
		System.out.println(p);
		
		
		int p1 = li.indexOf("kiwi");//Will return 0 
		System.out.println(p1);
		
		
		li.add("kiwi");
		System.out.println(li);
		int q = li.lastIndexOf("kiwi");
		System.out.println(q);
		
		//to get a particular value using index
		String r = li.get(1);
		System.out.println(r);
		
		//to check if the list is empty
		boolean s = li.isEmpty();
		System.out.println(s);
		
		//to print first 3 elements of the list
		System.out.println("**********first 3 elements in list**********");
		for (int z=0;z<3;z++) {
			System.out.println(li.get(z));
			
		}
		System.out.println("********************************************");
		
		//to clear all the values
		li.clear();
		System.out.println(li);
			
	
	}

}
