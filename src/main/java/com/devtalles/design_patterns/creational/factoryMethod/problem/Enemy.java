package com.devtalles.design_patterns.creational.factoryMethod.problem;

public class Enemy {

	protected String name;

	public Enemy(String name) {
		this.name = name;
	}

	public void attack() {
		System.out.println(name + " is attacking!");
	}
}
