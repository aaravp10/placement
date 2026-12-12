package com.srm;

interface Bird {

	int noofeyes = 2;

	public abstract void move();

}

class Parrot implements Bird {

	@Override

	public void move() {

	}

}

public class abstractclass {

	public static void main(String[] args) {

		Parrot b = new Parrot();

	}

}
