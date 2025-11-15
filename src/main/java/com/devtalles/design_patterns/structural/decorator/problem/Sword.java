package com.devtalles.design_patterns.structural.decorator.problem;

/*
 * Queremos tener una espada que pueda recibir mejoras. Quiero una espada de fuego, una espada de veneno, una espada de
 * fuego y veneno, etc.
 *
 * En el problema podemos ver que tenemos mucha herencia y muhisimo código repetido.
 * El problema principal es que las combinaciones puden ser muchas.
 */
public class Sword {

	public void attack() {
		System.out.println("Attacking with Sword! ⚔️");
	}
}
