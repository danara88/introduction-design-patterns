package com.devtalles.design_patterns.behavioral.strategy.solution.characters;

import com.devtalles.design_patterns.behavioral.strategy.solution.GameCharacter;
import com.devtalles.design_patterns.behavioral.strategy.solution.MeleeAttack;

/*
 * Ahora con la solución desacoplamos el personaje de su comportamiento de ataque.
 */
public class Warrior extends GameCharacter {

	public Warrior(String name) {
		super(name);

		/*
		 * Definir un comportamiento de ataque específico para el mago.
		 */
		this.attackStrategy = new MeleeAttack();
	}
}
