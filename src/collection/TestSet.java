package collection;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class TestSet {
	
	public static void main(String[] args) {
		
		Set<Integer> s=new HashSet<>();
		s.add(19);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(100);
		
		System.out.println(s);
		
		//to get the size of set
		int j = s.size();
		System.out.println(j);
		
		//to remove a value from set
		s.remove(40);
		System.out.println(s);
		
		//to check if set is empty or not
		boolean k = s.isEmpty();
		System.out.println(k);
		
		//to check if a particular value is present or not
		boolean l = s.contains(67);
		System.out.println(l);
		
		//to print all the values of set we can use advanced for loop
		for (Integer n : s) {
			System.out.println(n);
		}
		
		//to convert set into list so that we want to print only last few elements of the list
		System.out.println("Last two elements of the set are: ");
		List<Integer> l1=new LinkedList<>(s);
		int u = l1.size();
		for(int r=u-2;r<u;r++) {
			System.out.println(l1.get(r));
		}
		
	}

}
