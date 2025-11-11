package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class Troll extends Enemy {

	public Troll() {
		this.name = "Troll";
	}

	@Override
	public void attack() {
		System.out.println(name + " is attacking!");
	}
}
