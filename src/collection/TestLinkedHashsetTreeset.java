package collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class TestLinkedHashsetTreeset {
	
	public static void main(String[] args) {
		Set<Integer> s2=new HashSet<>();
		s2.add(19);
		s2.add(20);
		s2.add(30);
		s2.add(40);
		s2.add(10);
		System.out.println("Output of HashSet(i.e No order):");
		System.out.println(s2);
		
		Set<Integer> s=new LinkedHashSet<>();
		s.add(19);
		s.add(20);
		s.add(30);
		s.add(40);
		s.add(10);
		System.out.println("Output of Linked HashSet(i.e insertion order):");
		System.out.println(s);
		
		
		Set<Integer> s1=new TreeSet<>();
		s1.add(19);
		s1.add(20);
		s1.add(30);
		s1.add(40);
		s1.add(10);
		System.out.println("Output of Tree set(i.e. ascending order):");
		System.out.println(s1);
	}

}
