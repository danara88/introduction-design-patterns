package com.devtalles.design_patterns.creational.factoryMethod.solution;

/*
 * Esta super class nos ayuda a desacoplar la creacion de cada uno de
 * nuestros objetos.
 */
public abstract class Enemy {

	protected String name;

	public abstract void attack();
}
