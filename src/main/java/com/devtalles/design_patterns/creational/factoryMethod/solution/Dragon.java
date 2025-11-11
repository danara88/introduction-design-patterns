package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class Dragon extends Enemy {

	public Dragon() {
		this.name = "Dragon";
	}

	@Override
	public void attack() {
		System.out.println(name + " is attacking!");
	}
}
