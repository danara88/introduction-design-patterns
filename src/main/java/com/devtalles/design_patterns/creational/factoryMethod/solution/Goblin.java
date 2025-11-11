package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class Goblin extends Enemy {

	public Goblin() {
		this.name = "Goblin";
	}

	@Override
	public void attack() {
		System.out.println(name + " is attacking!");
	}
}
