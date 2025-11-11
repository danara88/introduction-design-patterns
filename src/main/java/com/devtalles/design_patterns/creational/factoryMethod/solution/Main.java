package com.devtalles.design_patterns.creational.factoryMethod.solution;

public class Main {

	public static void main(String[] args) {
		/*
		 * Siempre estamos trabajando con clases abstractas, y nunca
		 * con clases concretas.
		 */
		EnemyFactory goblinFactory = new GoblinFactory();
		EnemyFactory dragonFactory = new DragonFactory();

		Enemy goblin = goblinFactory.createEnemy();
		Enemy dragon = dragonFactory.createEnemy();

		goblin.attack();
		dragon.attack();
	}
}
