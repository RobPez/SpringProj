package com.pezzy.SpringProj;

public class Alien {
	private int age;
	private Laptop lap ;
	public Alien () {
		System.out.println("Oggetto creato");
	}
	public Alien (int i) {
		this.age=i;
	}
	
	
	
	public Alien(int age, Laptop lap) {
		//prova git
		super();
		this.age = age;
		this.lap = lap;
	}
	public void code () {
		System.out.println("coding..999");
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		System.out.println("chiamato setter della classe");
		this.age = age;
	}

}
