package cas.Estela;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		// solicitar datos al usuario: clase Scanner (similar a input de py)
		// pero como es una clase externa hay que importarla
		// he puesto Scanner, ctrl espacio y el primero es el import
		
		Scanner sc = new Scanner(System.in);
				//System.in es el teclado
		System.out.println("Introduce un numero: "); // lo introducido por teclado es texto por defecto
		int n1 = sc.nextInt();
		// al poner el sc.next y ctrl espacio te sale el listado de conversiones
		
		System.out.println("Introduce un numero: "); // lo introducido por teclado es texto por defecto
		int n1 = sc.nextInt();

	}

}
