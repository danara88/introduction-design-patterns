package com.devtalles.design_patterns.behavioral.strategy.problem;

/*
 * Problema: Esta clase implementa el comportamiento de ataque.
 */
public class Archer {
	private String name;

	public Archer(String name) {
		this.name = name;
	}

	/*
	 * Este es el comportamiento que queremos cambiar.
	 */
	public void attack() {
		System.out.println(name + " attacks with a bow!");
	}
}
