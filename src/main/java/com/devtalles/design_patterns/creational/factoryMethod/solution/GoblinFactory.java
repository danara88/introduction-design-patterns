package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class GoblinFactory extends EnemyFactory {

	@Override
	public Enemy createEnemy() {
		return new Goblin();
	}
}
