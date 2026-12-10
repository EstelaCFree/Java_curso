package es.Condicional;

import java.util.Scanner;

public class ParImpar {

	public static void main(String[] args) {
	
		Scanner sc args= new Scanner(System.in);
		System.out.println("Introduce un número entero: ");
		int numero = sc.nextInt();
		
		// siempre la condición va entre paréntesis
		if (numero % 2 == 0) {
			System.out.println("El número " + numero + " es par");
		} else {
			System.out.println("El número " + numero + " es impar");
		}
		// si solo hay una línea no es necesario poner llaves

	}

}
