package es.Condicional;

import java.util.Scanner;

public class Cine {
	
	public static void main(String [] args) {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce edad del cliente: ");
		int edad = sc.nextInt();
				
		if (edad < 12) {
			System.out.println("La entrada cuesta 6€");
		} else if (edad >= 65) {
			double descuento = 10 + 0.4;
			System.out.println("La entrada cuesta " + descuento + " €");
		} else {
			System.out.println("La entrada cuesta 10€");
		}

	}

}
