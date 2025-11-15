package com.devtalles.design_patterns.structural.decorator.solution;

public class PoisonDecorator extends WeaponDecorator {

	public PoisonDecorator(Weapon decoratedWeapon) {
		super(decoratedWeapon);
	}

	public void attack() {
		super.attack();
		System.out.println("☠️ Adding poison damage! ☠️");
	}
}
