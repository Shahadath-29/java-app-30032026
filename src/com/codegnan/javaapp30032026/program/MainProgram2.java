package com.codegnan.javaapp30032026.program;

import com.codegnan.javaapp30032026.mathematics.MathOperations;

public class MainProgram2 {
	public static void main(String[] args) {
		MathOperations mathOperations = new MathOperations();
		
		System.out.println(mathOperations.alpha);
		System.out.println(mathOperations.beta);
		System.out.println(mathOperations.gamma);
		mathOperations.operation3();
		mathOperations.operation4();
	}

}
