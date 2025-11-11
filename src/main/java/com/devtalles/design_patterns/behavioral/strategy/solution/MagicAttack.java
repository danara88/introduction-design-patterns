package com.devtalles.design_patterns.behavioral.strategy.solution;

/*
 * Gracias al patron de diseño Strategy, esta clase implementa el comportamiento de ataque que queremos.
 * Implementamos comportamientos con una clase concreta.
 */
public class MagicAttack implements AttackStrategy{

	/*
	 * Implementación concreta del comportamiento de ataque.
	 */
	@Override
	public void attack(String name) {
		System.out.println(name + " attacks with magic!");
	}
}
