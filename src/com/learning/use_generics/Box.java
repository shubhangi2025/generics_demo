package com.learning.use_generics;

//Example of Generics class
class Box<T>{// T is a placeholder for type
	
	private T value;
	
	public void set(T value) {
		this.value = value;
	}
	public T get() {
		return value;
	}
}
