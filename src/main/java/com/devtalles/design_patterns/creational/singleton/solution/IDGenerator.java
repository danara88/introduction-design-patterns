package com.devtalles.design_patterns.creational.singleton.solution;

public class IDGenerator {

	/*
	 * Creamos una instancia de tipo estática.
	 */
	private static IDGenerator instance;
	private int currentId;

	/*
	 * Si no genero un constructor, por default Java crea uno público.
	 * Por ello creamos un constructor privado para evitar que se creen
	 * instancias de esta clase desde fuera.
	 * Con esto tenemos solo una instancia.
	 */
	private IDGenerator() {
	}

	public static IDGenerator getInstance() {
		if (instance == null) {
			instance = new IDGenerator();
		}
		return instance;
	}

	public int generateId() {
		return ++ currentId;
	}
}
