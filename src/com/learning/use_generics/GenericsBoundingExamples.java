package com.learning.use_generics;

import java.util.List;



public class GenericsBoundingExamples {

	/*Unbounded Wildcard <?>
	 * 
	 * Wildcards (?) allow flexibility when working with unknown types.
	 * ✅ Accepts List<String>, List<Integer>, etc.
	 * */
	public static void printList(List<?> list) {
		for(Object obj: list) {
			System.out.println(obj);
		}
	}
	
	/* Upper Bounded Wildcard <? extends T>
	 * Restricts to T or subclasses of T.
	 * ✅ Accepts List<Integer>, List<Double>, etc.
	 * 
	 * addNumbers() excepts only numbers list
	 */
		
	public void addNumbers(List<? extends Number> numbers) {
		Double sum = 0.0;
		for(Number num: numbers) {
			sum += num.doubleValue();
		}
	}
	
	
	/*Lower Bounded Wildcard <? super T>
		Restricts to T or superclasses of T.
	 * ✅ Accepts List<Integer>, List<Number>, List<Object>, etc.
	 */
	
	public static void addIntegerNumbers(List<? super Integer> list) {
	    list.add(10);  // ✅ Allowed
	    list.add(20);
	    // list.add(3.14); // ❌ Not allowed (only Integer or its superclasses)
	}

	/*
	 * 
	 */
}
