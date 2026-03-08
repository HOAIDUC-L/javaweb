package com.example.springpet;

import java.io.Serializable;

public class Pet implements Serializable {

	private String name;
	private String type;
	private int age;

	public Pet(String name, String type, int age) {
		this.name = name;
		this.type = type;
		this.age = age;
	}

	public void makeNoise() {
		if (type.equalsIgnoreCase("cat")) {
			System.out.println(name + " cat says meow");
		} else if (type.equalsIgnoreCase("dog")) {
			System.out.println(name + " dog says woof");
		} else {
			System.out.println(name + " " + type + " makes noise");
		}
	}

	@Override
	public String toString() {
		return "Pet [type=" + type + ", name=" + name + ", age=" + age + "]";
	}
}