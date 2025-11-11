package com.devtalles.design_patterns.behavioral.strategy.solution;

public abstract class GameCharacter {

	private final String name;
	protected AttackStrategy attackStrategy;

	public GameCharacter(String name) {
		this.name = name;
	}

	public void setAttackStrategy(AttackStrategy attackStrategy) {
		this.attackStrategy = attackStrategy;
	}

	public void attack() {
		if (attackStrategy != null) {
			attackStrategy.attack(name);
		} else {
			System.out.println(name + " has no attack strategy!");
		}
	}
}
