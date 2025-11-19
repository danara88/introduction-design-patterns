package com.devtalles.design_patterns.creational.builder.solution;

/*
 * GameCharacter: Es la clase externa
 */
public class GameCharacter {

	private final String name;
	private final String type;

	/*
	 * Problema: Tenemos muchos parámetros en el constructor, lo que dificulta la creación de
	 * objetos y la legibilidad del código.
	 */
	public GameCharacter(Builder builder) {
		this.name = builder.name;
		this.type = builder.type;
	}

	public void showStats() {
		System.out.println(name);
		System.out.println("Type: " + type);
	}

	/*
	 * Builder: Es la clase interna y estática
	 */
	public static class Builder {

		private String name;
		private String type;

		public Builder withName(String name) {
			this.name = name;
			return this; // Retornar siempre el objecto con la propiedad seteada
		}

		public Builder withType(String type) {
			this.type = type;
			return this; // Retornar siempre el objecto con la propiedad seteada
		}

		/*
		 * Final methos para construir el objeto
		 */
		public GameCharacter build() {
			return new GameCharacter(this);
		}
	}
}
