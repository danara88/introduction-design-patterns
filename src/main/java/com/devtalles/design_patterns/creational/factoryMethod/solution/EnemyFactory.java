package com.devtalles.design_patterns.creational.factoryMethod.solution;

/*
 * Este es nuestro Factory Abstracto, el cual nos ayudara a crear
 * diferentes tipos de enemigos sin necesidad de acoplar la creacion
 * de los mismos en nuestro codigo.
 * Esta es una fábrica específica de enemigos.
 */
public abstract class EnemyFactory {

	public abstract Enemy createEnemy();
}
