package es.Fundae;

import java.util.Scanner;

public class Calculadora {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce un numero: ");
		double num1 = sc.nextDouble();
		System.out.println("Introduce otro numero: ");
		double num2 = sc.nextDouble();
		System.out.println("Introduce una operación (+, -, *, /): ");
		char operacion = sc.next().charAt(0);
		
		switch (operacion) {

			case '+':
				double suma = num1 + num2;
				System.out.println("El resultado es " + suma);
				break;
			// la profesora no ha creado la variable
			// (n1 + " + " + n2 + " = " + (n1 + n2))

			case '-':
				double resta = num1 - num2;
				System.out.println("El resultado es " + resta);
				break;
			
			case '*':
				double mult = num1 * num2;
				System.out.println("El resultado es " + mult);
				break;
			
			case '/':
				double div = num1 / num2;
				System.out.println("El resultado es " + div);
				break;
			
			default:
				System.out.println("Operación no válida");
		
		// le he preguntado cómo limitar el resultado a dos decimales y me ha dicho que con printf
		// incluir en los apuntes un ejemplo

	}

}
