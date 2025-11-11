package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class TrollFactory extends EnemyFactory {

	@Override
	public Enemy createEnemy() {
		return new Troll();
	}
}
