package com.devtalles.design_patterns.structural.decorator.solution;

/*
 * CLASE DECORADORA ABSTRACTA
 */
public abstract class WeaponDecorator implements Weapon {

	protected final Weapon decoratedWeapon;

	public WeaponDecorator(Weapon decoratedWeapon) {
		this.decoratedWeapon = decoratedWeapon;
	}

	@Override
	public void attack() {
		decoratedWeapon.attack();
	}
}
