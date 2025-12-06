package com.collection;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Vector;

public class Collection {

	public static void main(String[] args) {
		
		
//		ArrayList<Integer> ar=new ArrayList<Integer>();
//		ar.add(10);
//		ar.add(20);
//		ar.add(30);
//		ar.add(40);
//		ar.add(50);
//        
//		System.out.println(ar);
//		
//		ListIterator<Integer> li=ar.listIterator();
//		
//		while(li.hasNext()) {
//			System.out.println(li.next());
//		}
//		
//		ArrayList<String> al=new ArrayList<String>();
//		al.add("sanket");
//		al.add("pratik");
//		al.add("Omkar");
//		al.add("sanket");
//		al.add(null);
//		
//		System.out.println(al);
//		
//		ArrayList<Integer> arr=new ArrayList<Integer>();
//		arr.add(60);
//		arr.add(70);
//		arr.add(80);
//		
//		al.addAll(al);
//		ar.addAll(arr);
//		System.out.println(ar);
//		System.out.println(al);
//		
//		System.out.println(arr.contains(80));
//		System.out.println(arr.get(2));
//		System.out.println(arr.remove(0));
//		System.out.println("After remove Oth index element:"+arr);
//		arr.clear();
//		System.out.println(arr);
//
		
		
//		LinkedList<Integer> li=new LinkedList<Integer>();
//		li.add(22);
//		li.add(33);
//		li.add(44);
//		li.add(55);
//		
//		System.out.println(li);
//		li.addFirst(11);
//		System.out.println(li);
//		li.addLast(66);
//		System.out.println(li);
//		System.out.println(li.peek());
//		System.out.println(li.peekFirst());
//		System.out.println(li.peekLast());
//		System.out.println(li.poll());
//		System.out.println(li);
//		System.out.println(li.pollLast());
//		System.out.println(li);
//		System.out.println(li.pop());
//		System.out.println(li);
//		li.push(22);
//		System.out.println(li);
//		li.push(66);
//		System.out.println(li);
//		li.remove(2);
//		
//		System.out.println(li);
//		li.removeFirst();
//		System.out.println(li);
//		
//		Iterator<Integer> i=li.iterator();
//		
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
		
		
//		Vector<Integer> v=new Vector<Integer>();
//		v.add(11);
//		v.add(22);
//		v.add(33);
//		v.add(44);
//		v.remove(0);
//		System.out.println(v);
//		System.out.println(v.get(2));
		
		
		
//		Set<Integer> s=new HashSet<Integer>();
//		s.add(11);
//		s.add(22);
//		s.add(33);
//		s.add(44);
//		s.add(55);
//		s.add(null);
//		System.out.println(s);
		
//		LinkedHashSet<Integer> li=new LinkedHashSet<Integer>();
//		li.add(null);
//		li.add(11);
//		li.add(12);
//		li.add(13);
//		li.add(14);
//		System.out.println(li);
//		
//		TreeSet<Integer> t=new TreeSet<Integer>();
//		t.add(66);
//		t.add(55);
//		t.add(33);
//		t.add(77);
//		t.add(33);
//		System.out.println(t);
		
		
//		HashMap<Integer, String> hm=new HashMap<Integer, String>();
//		hm.put(1,"sanket");
//		hm.put(4,"Om");
//		hm.put(5,"Suraj");
//		hm.put(2,"sanket");
//		hm.put(6,"Om");
//		hm.put(0,"Suraj");
//	
//		System.out.println(hm);
//		
//		
//		TreeMap<Integer, String > tm=new TreeMap<Integer, String>();
//		tm.put(4, "sanket");
//		tm.put(7, "Omkar");
//		tm.put(10, "Ram");
//		tm.put(9, "Ravi");
//		tm.put(3, "Suraj");
//		
//		System.out.println(tm.get(10));
		
		
		
		PriorityQueue<Integer> p=new PriorityQueue<Integer>();
		p.add(11);
		p.add(13);
		p.add(14);
		p.add(12);
		System.out.println(p);
		
		Deque<Integer> d=new ArrayDeque<Integer>();
		
		
		
		
	}

}
