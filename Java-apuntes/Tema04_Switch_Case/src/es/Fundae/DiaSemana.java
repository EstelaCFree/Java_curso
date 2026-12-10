package es.Fundae;

import java.util.Scanner;

public class DiaSemana {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Introduce el día de la semana (l, m, x, j, v, s, d): ");
		char dia = sc.next().toLowerCase().charAt(0);
		//char no admite métodos porque es tipo primitivo, entonces uso el método de scanner sc.next() que da string
		//entonces le aplico el método de poner en minúscula y luego el método para coger una letra
		//y entonces eso te devuelve una letra minúsculas que ya es char
		
		switch (dia) {
		// la expresión de switch debe ser de ciertos tipos: byte, short, int, long, char, String, enumerados
		// por qué no los float? porque no son exactos. Pi no es = 3.14
			case 'l':
				System.out.println("Es lunes");
				break;
				// el break es obligatorio si sólo quieres que haga ese
				// sin break desde que encuentra el que sí es, ejecuta todo los demás
			case 'm':
				System.out.println("Es martes");
				break;
			
			case 'x':
				System.out.println("Es miércoles");
				break;
			
			case 'j':
				System.out.println("Es jueves");
				break;
			
			case 'v':
				System.out.println("Es viernes");
				break;
			
			case 's':
				System.out.println("Es sábado");
				break;
			
			case 'd':
				System.out.println("Es domingo");
				break;
			
			// no he podido copiar el último case que sería similar a un else. default?
		}

	}

}
