package com.karen;

import java.util.Scanner;

public class PedirPW {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		// declaro la variable del password
		String pw = null;
		
		// pedir contraseña hasta que acierte
		do {
			System.out.println("Introduce tu password: ");
			pw = sc.next();
			
		} while (!"curso".equals(pw));
		// quiere decir mientras pw no sea (!) igual que curso
		
		System.out.println("Contraseña correcta");

	}

}
