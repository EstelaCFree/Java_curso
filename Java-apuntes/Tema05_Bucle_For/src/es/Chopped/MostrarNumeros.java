package es.Chopped;

public class MostrarNumeros {

	public static void main(String[] args) {
		
		for(int num = 1; num <= 10; num++) {
			// a esto se le llama la variable contador: variable; condición; modificador
			System.out.println(num);
		}
		System.out.println("________________________");
		
		//del 10 al 1
		
		for(int num = 10; num >= 1; num--) {
			// a esto se le llama la variable contador: variable; condición; modificador
			System.out.println(num);
		}
		System.out.println("________________________");
		
		//del 1 al 10 de 2 en 2
		
		for(int num = 0; num <= 10; num+=2) {
			// a esto se le llama la variable contador: variable; condición; modificador
			System.out.println(num);
		}
		System.out.println("________________________");

	}
	// por qué me da error este cierre
