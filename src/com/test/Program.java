package com.test;

import java.util.random.RandomGenerator;

record User(String name, int userId) {
	
}

sealed class Shape
	permits Circle, Rectangle, Square, Triangle{
	
	public void print() {
		System.out.println("In Shape");
	}
}

public class Program {

	public static void main(String[] args) {
		RandomGenerator generator = RandomGenerator.of("L64X128MixRandom");
		System.out.println(generator.nextDouble());

	}

	
	
	public static void main3(String[] args) {
		String day = "Sunday";
		
		switch(day) {
		case "Monday" -> System.out.println("8 AM");
		//break;
		case "Saturday", "Sunday" -> System.out.println("6 AM");
		//break;
		default -> System.out.println("7 AM");
		}
	}
	
	
	public static void main2(String[] args) {
		Shape s = new Circle();
		s.print();
		
		if(s instanceof Circle) {
			s.print();
		}
		
		Circle c = (Circle) s;
		c.print();
	}
	
	
	public static void main1(String[] args) {
		User u = new User("Nikhil",10);
		System.out.println(u.name()+" "+u.userId());
		
	}

}
