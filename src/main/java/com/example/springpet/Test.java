package com.example.springpet;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	private IOservice iOService;

	public void setIOService(IOservice iOService) {
		this.iOService = iOService;
	}

	public void run() {

		List<Pet> pets = new ArrayList<>();

		pets.add(new Pet("Mowzer", "cat", 2));
		pets.add(new Pet("Buddy", "dog", 3));
		pets.add(new Pet("Tom", "cat", 4));

		// save to file
		iOService.savePet(pets);

		// read from file
		List<Pet> savedPets = iOService.getPets();

		// loop and make noise
		for (Pet p : savedPets) {
			p.makeNoise();
		}
	}

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

		Test test = (Test) context.getBean("testBean");

		test.run();
	}
}