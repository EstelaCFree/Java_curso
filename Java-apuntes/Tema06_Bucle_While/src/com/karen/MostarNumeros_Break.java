package com.karen;

public class MostarNumeros_Break {

	public static void main(String[] args) {
		
		int num = 1;
		
		while (true) {
			System.out.println(num);
			num++;
			
			if (num > 10) {
				break; // Finaliza el bucle
			}
		}

	}

}
