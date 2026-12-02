package com.example;

public class AppMain {

	public static void main(String[] args) {
		
		System.out.println("Bienvenidos al curso de Java");
		
		/* Para comentar
		 * varias lineas
		 */
		
		// Crear una variable de cada tipo primitivo y mostrarlo por consola
		// Numerico - entero
		byte numByte = 5; // 8 bits
		short numShor = 678; // 16 bits
		int numInt = 548766666; //32 bits tipo por defecto para enteros
		long numLong = 75555661589993L; // 64 bits, para lo que hay que poner L o l
		
		// Numerico - real
		float numFloat = 3.14F; // 32 bits pero hay que poner F o f
		double numDouble = 5784.9827; // 64 bits que es el tipo por defecto para enteros
		
		// Booleano
		boolean soltero = true; // siempre en min
		
		// Caracteres. Un solo caracter y con comillas simples
		char caracter = 't';
		char charnum = '3';
		char saltolinea = '\n';
		
		// String es una clase, no un tipo. Siempre comillas dobles
		
		String mensaje = "Texto de prueba";
		
		System.out.println("Tipo byte: " + numByte + " Tipo short: " + numShor + " Tipo int: " + numInt);
		// No incluye espacios, hay que ponerlos aposta
		System.out.println("Tipo long: " + numLong);
		System.out.println("Tipo float: " + numFloat + " Tipo double: " + numDouble);
		System.out.println("Tipo booleano: " + soltero);
		System.out.println("Tipo char: " + caracter);
		System.out.println("Tipo String: " + mensaje);

	}

}
