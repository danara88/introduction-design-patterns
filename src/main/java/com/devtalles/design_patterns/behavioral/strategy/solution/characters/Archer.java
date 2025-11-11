package com.devtalles.design_patterns.behavioral.strategy.solution.characters;

import com.devtalles.design_patterns.behavioral.strategy.solution.BowAttack;
import com.devtalles.design_patterns.behavioral.strategy.solution.GameCharacter;

/*
 * Ahora con la solución desacoplamos el personaje de su comportamiento de ataque.
 */
public class Archer extends GameCharacter {

	public Archer(String name) {
		super(name);

		/*
		 * Definir un comportamiento de ataque específico para el arquero.
		 */
		this.attackStrategy = new BowAttack();
	}
}
