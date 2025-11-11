package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class DragonFactory extends EnemyFactory {

	@Override
	public Enemy createEnemy() {
		return new Dragon();
	}
}
