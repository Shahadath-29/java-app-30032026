package com.codegnan.javaapp30032026.program;

import com.codegnan.javaapp30032026.mathematics.MathOperations;

public class MainProgram1 {
	public static void main(String[] args) {
		
		MathOperations mathOperations1 = new MathOperations();
		MathOperations mathOperations2 = new MathOperations();
		MathOperations mathOperations3 = new MathOperations();
		
		System.out.println(mathOperations1.sine);
		System.out.println(mathOperations2.sine);
		System.out.println(mathOperations3.sine);
		
		mathOperations2.sine=99;
		
		System.out.println(mathOperations1.sine);
		System.out.println(mathOperations2.sine);
		System.out.println(mathOperations3.sine);
		
		
		/*System.out.println(mathOperations1.alpha);
		System.out.println(mathOperations2.alpha);
		System.out.println(mathOperations3.alpha);
		
		mathOperations2.alpha=99;
		
		System.out.println(mathOperations1.alpha);
		System.out.println(mathOperations2.alpha);
		System.out.println(mathOperations3.alpha);*/
		
		/*System.out.println(MathOperations.sine);
		System.out.println(MathOperations.cos);
		System.out.println(MathOperations.teta);
		MathOperations.operation1();
		MathOperations.operation2();*/
		
		
	  /*MathOperations mathOperations = new MathOperations();
		System.out.println(mathOperations.sine);
		System.out.println(mathOperations.cos);
		System.out.println(mathOperations.teta);
		mathOperations.operation1();
		mathOperations.operation2();*/
	}

}
