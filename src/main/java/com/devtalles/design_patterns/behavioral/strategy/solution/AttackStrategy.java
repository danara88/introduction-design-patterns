package com.devtalles.design_patterns.behavioral.strategy.solution;

/*
 * Implementamos el patrón de diseño: Strategy.
 * Al localizar el comportamiento que queremos cambiar (el ataque),
 * lo extraemos a una interfaz separada.
 */
public interface AttackStrategy {
	void	attack(String name);
}
