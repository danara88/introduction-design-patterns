package com.devtalles.design_patterns.behavioral.strategy;

import com.devtalles.design_patterns.behavioral.strategy.solution.GameCharacter;
import com.devtalles.design_patterns.behavioral.strategy.solution.MagicAttack;
import com.devtalles.design_patterns.behavioral.strategy.solution.characters.Archer;
import com.devtalles.design_patterns.behavioral.strategy.solution.characters.Mage;
import com.devtalles.design_patterns.behavioral.strategy.solution.characters.Warrior;

public class Main {

	public static void main(String[] args) {
		GameCharacter archer = new Archer("Daniel");
		GameCharacter mage = new Mage("Javier");
		GameCharacter warrior = new Warrior("Carlos");

		archer.attack();
		mage.attack();
		warrior.attack();

		/*
		 * Puedo cambiar de una manera fácil el comportamiento de ataque en tiempo de ejecución.
		 */
		archer.setAttackStrategy(new MagicAttack());
		archer.attack();
	}
}
