package com.devtalles.design_patterns.structural.decorator.problem;

/*
 * Como quiero una espada que pueda recibir mejoras. Quiero una espada de fuego, una espada de veneno, una espada de
 * fuego y veneno, etc. Por ello extiendo de espada.
 */
public class FirePoisonSword extends Sword {

	@Override
	public void attack() {
		super.attack();
		System.out.println("Attacking with Fire Poison Sword! ☠️");
	}
}
