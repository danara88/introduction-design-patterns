package com.devtalles.design_patterns.behavioral.strategy.solution.characters;

import com.devtalles.design_patterns.behavioral.strategy.solution.GameCharacter;
import com.devtalles.design_patterns.behavioral.strategy.solution.MagicAttack;

/*
 * Ahora con la solución desacoplamos el personaje de su comportamiento de ataque.
 */
public class Mage extends GameCharacter {

	public Mage(String name) {
		super(name);

		/*
		 * Definir un comportamiento de ataque específico para el mago.
		 */
		this.attackStrategy = new MagicAttack();
	}
}
