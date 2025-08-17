package testmap;

import java.util.Collection;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;

public class TestingMap {
	
	public static void main(String[] args) {
		
		Map<Character,String> m=new HashMap<>();
		m.put('a', "Delhi");
		m.put(null, "Bangalore");
		m.put(null, "Mumbai");
		m.put('d', null);
		m.put('e', null);
		m.put('f', "nawada");
		//System.out.println("Hashmap:");
		//System.out.println(m);
	
		
		Map<Character,String> m1=new LinkedHashMap<>();
		m1.put('a', "Delhi");
		m1.put(null, "Bangalore");
		m1.put(null, "Mumbai");
		m1.put('d', null);
		m1.put('e', null);
		m1.put('f', "nawada");
		//System.out.println("Linked Hashmap:");
		//System.out.println(m1);
		
		
		Map<Character,String> m2=new TreeMap<>();
		m2.put('a', "Delhi");
		m2.put('b', "Bangalore");
		m2.put('c', "Mumbai");
		m2.put('d', null);
		m2.put('e', null);
		m2.put('f', "nawada");
		//System.out.println("Tree map:");
		//System.out.println(m2);
		
		
		
		Map<Character,String> m3=new Hashtable<>();
		m3.put('a', "Delhi");
		m3.put('b', "Bangalore");
		m3.put('c', "Mumbai"); 
		m3.put('d', "london");
		m3.put('e', "paris");
		m3.put('f', "nawada");
		System.out.println("Hashtable:");
		System.out.println(m3);
		
		//to get value for a given key
		String w = m3.get('a');
		System.out.println(w);
		
		
		boolean g = m3.containsKey('d');
		System.out.println(g);
		
		boolean h = m3.containsValue("goa");
		System.out.println(h);
		
		//to print all the keys in map
		Set<Character> i = m3.keySet();
		System.out.println(i);
		
		//to print all the values in a map
		Collection<String> j = m3.values();
		System.out.println(j);
				
		//to get a set of all key-value pairs (entries) in a Map
		Set<Entry<Character, String>> k = m3.entrySet();
		System.out.println(k);
		
		//to iterate over each key value pair in map
		for(Entry<Character, String> z : k) {
			System.out.println(z);
		}
		
		
	}	
}
