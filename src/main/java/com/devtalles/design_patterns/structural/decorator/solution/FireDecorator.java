package com.devtalles.design_patterns.structural.decorator.solution;

public class FireDecorator extends WeaponDecorator {

	public FireDecorator(Weapon decoratedWeapon) {
		super(decoratedWeapon);
	}

	public void attack() {
		super.attack();
		System.out.println("🔥 Adding fire damage! 🔥");
	}
}
