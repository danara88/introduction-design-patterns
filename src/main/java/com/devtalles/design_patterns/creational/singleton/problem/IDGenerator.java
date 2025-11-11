package com.devtalles.design_patterns.creational.singleton.problem;

public class IDGenerator {

	private int currentId = 0;

	public int generateId() {
		return ++ currentId;
	}
}
