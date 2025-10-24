package com.learning.use_generics;

public class NumberBox<T extends Number> {

	private T value;
	
	public void set(T value) {
		this.value = value;
	}
	
	public T get() {
		return value;
	}
}
