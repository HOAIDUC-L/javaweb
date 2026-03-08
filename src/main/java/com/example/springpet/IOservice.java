package com.example.springpet;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

public class IOservice {

	private final String FILE_NAME = "pets.txt";

	public void savePet(List<Pet> pets) {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME));

			oos.writeObject(pets);
			oos.close();

			System.out.println("Saved pets to file successfully!");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public List<Pet> getPets() {

		List<Pet> pets = new ArrayList<>();

		try {
			ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME));

			pets = (List<Pet>) ois.readObject();
			ois.close();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return pets;
	}
}