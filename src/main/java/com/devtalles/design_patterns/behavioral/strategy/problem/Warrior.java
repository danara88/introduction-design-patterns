package com.devtalles.design_patterns.behavioral.strategy.problem;

/*
 * Problema: Esta clase implementa el comportamiento de ataque.
 */
public class Warrior {
	private String name;

	public Warrior(String name) {
		this.name = name;
	}

	/*
	 * Este es el comportamiento que queremos cambiar.
	 */
	public void attack() {
		System.out.println(name + " attacks with hands!");
	}
}
