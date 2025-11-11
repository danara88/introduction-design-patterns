package com.devtalles.design_patterns.behavioral.observer.problem;

public class Player {

	private int health;

	public Player() {
		this.health = 100;
	}

	public void takeDamage(int damage) {
		this.health -= damage;
		System.out.println("Player took " + damage + " damage, current health: " + this.health);

		/*
		 * Notificar directamente a cada componente del sistema.
		 * Esto es un problema ya que estamos teniendo alto acoplamiento. Player conoce y controla todos los componentes que deben ser notificados.
		 * Esto trae muchos problemas:
		 * 1. Dificulta el mantenimiento.
		 * 2. Alto acoplamiento.
		 * 3. Dificulta la escalabilidad, ya que cada vez que se agrega un nuevo componente, se debe modificar esta clase.
		 */
		updateHealthBar();
		logDamage(damage);
		checkAchivements();
	}

	private void updateHealthBar() {
		System.out.println("♥️ Health bar updated to: " + this.health);
	}

	private void logDamage(int damage) {
		System.out.println("Player took damage: " + damage);
	}

	private void checkAchivements() {
		if (health < 50) {
			System.out.println("Achievement unlocked: Survivor!");
		}
	}
}
