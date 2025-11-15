package com.devtalles.design_patterns.structural.decorator.solution;

public class Main {

	public static void main(String[] args) {
		/*
		 * Esta es la espada básica.
		 */
		Weapon sword = new Sword();
		sword.attack();

		System.out.println("----------------");

		/*
		 * Ahora decoramos la espada con fuego 🔥.
		 */
		Weapon fireSword = new FireDecorator(sword);
		fireSword.attack();

		System.out.println("----------------");

		/*
		 * Ahora decoramos la espada con veneno ☠️.
		 */
		Weapon poisonSword = new PoisonDecorator(fireSword);
		poisonSword.attack();
	}
}
