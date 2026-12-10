package com.karen;

public class ejercicio1 {

	public static void main(String[] args) {
		// Mostrar nums de 1 al 50 pero no los múltiplos de 3
		
		for (int num = 1; num <= 50; num++) {
			if (num % 3 == 0) {
				continue;
			}
			System.out.println(num);
		}
		

	}

}
