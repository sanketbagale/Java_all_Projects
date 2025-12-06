package com.javacollections;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class collections {

	public static void main(String[] args) {
//		ArrayList<Integer> ar=new ArrayList<Integer>();
//		ar.add(11);
//		ar.add(22);
//		ar.add(33);
//		ar.add(44);
//		ar.add(55);
//		ar.add(null);
//		System.out.println(ar);
//		
//		Iterator<Integer> i=ar.iterator();
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
		
		
//		ar.remove(0);
//		
//		
//		ArrayList<Integer> al=new ArrayList<Integer>();
//		al.add(66);
//		al.add(77);
//		al.add(88);
//		
//		
//		System.out.println(ar);
//	    al.addAll(ar);
//		System.out.println(al);
//		
//		
//		System.out.println(al.get(0));
//		System.out.println(al.contains(77));
//		
//		al.clear();
//		System.out.println(al);
//		
		
//		LinkedList<Integer> li=new LinkedList<Integer>();
//		li.add(33);
//		li.add(44);
//		li.addFirst(22);
//		li.addLast(55);
//		
//		
//		Iterator<Integer> i=li.iterator();
//		
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
//		
//		
//		System.out.println(li);
//		
//		System.out.println(li.peek());
//		
//		System.out.println(li.poll());
//		System.out.println(li);
//		
//		System.out.println(li.remove(1));
//		
//		System.out.println(li);
//		
//		li.add(null);
//		
//		System.out.println(li);
//		
		
//		Vector<Integer> v=new Vector<Integer>();
//		v.add(11);
//		v.add(12);
//		v.add(13);
//		v.add(14);
//        
//		System.out.println(v);
//		
//		v.remove(3);
//		
//		System.out.println(v);
//		
		
		
//		HashSet<Integer> hs=new HashSet<Integer>();
//		hs.add(22);
//		hs.add(33);
//		hs.add(44);
//		hs.add(55);
//		
//		hs.add(66);
//		hs.add(null);
//		
//		System.out.println(hs);

//	   LinkedHashSet<Integer> lh=new LinkedHashSet<Integer>();
//	   lh.add(11);
//	   lh.add(12);
//	   lh.add(13);
//	   lh.add(14);
//	   
//	   System.out.println(lh);
		
//		TreeSet<Integer>  t=new TreeSet<Integer>();
//		t.add(5);
//		t.add(4);
//		t.add(3);
//		t.add(2);
//	
//		
//		System.out.println(t);
// 	   
//		
//		HashMap<Integer, String> hm=new HashMap<Integer, String>();
//		hm.put(10,"Sanket");
//		hm.put(2,"Pratik");
//		hm.put(3, "Suraj");
//		hm.put(5,"Sanket");
//		hm.put(4,"Pratik");
//		hm.put(8, "Suraj");
//		hm.put(9, "om");
//		
//		System.out.println(hm);
//	   System.out.println(hm.get(2));
//	   System.out.println(hm.get(3));
	   
	   
	   
	   
//	   LinkedHashMap<Integer, String> lh =new LinkedHashMap<Integer, String>();
//	   lh.put(10,"Sanket");
//		lh.put(2,"Pratik");
//		lh.put(3, "Suraj");
//		lh.put(5,"Sanket");
//		lh.put(4,"Pratik");
//		lh.put(8, "Suraj");
//		lh.put(9, "om");
//		
//		System.out.println(lh);
		
		
		TreeMap<Integer,String> tm=new TreeMap<Integer, String>();
		tm.put(10,"Sanket");
		tm.put(2,"Pratik");
		tm.put(3, "Suraj");
		tm.put(5,"Sanket");
		tm.put(4,"Pratik");
		tm.put(8, "Suraj");
		tm.put(9, "om");
	
		System.out.println(tm);
	}

}
