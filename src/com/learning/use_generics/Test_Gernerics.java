package com.learning.use_generics;

import java.util.ArrayList;
import java.util.List;

public class Test_Gernerics {

	public static void main(String[] args) {
		// Why Generics
		//Before Generics
		List list = new ArrayList();
		list.add("Hello");
		// list.add(10); // No compile-time error! Runtime error if accessed incorrectly

		String s = (String) list.get(0);
		
		// After Generics
		List<String> list1 = new ArrayList();
		list1.add("Hello");
		// list.add(10); // Compile-time error

		String s1 = list1.get(0);
		
		// Generics classes
		
		 Box<String> box1 = new Box();
		 box1.set("Hello");
		 
		 Box<Integer> box2 = new Box();
		 box2.set(10);
		 
		 // Generics methods
		 
		 Integer[] intArray = {1,2,3};
		 String[] stringArray = {"A","B","C"};
		 Utils.printArray(intArray);
		 Utils.printArray(stringArray);
		 
		 // Bounded Type Parameters
		 
		 NumberBox<Integer> numberBox1 = new NumberBox<Integer>();
		 //NumberBox<String> numberBox2 = new NumberBox<String>();// Compile time error
		 
		 List<String> names = new ArrayList<String>();
	}
}
