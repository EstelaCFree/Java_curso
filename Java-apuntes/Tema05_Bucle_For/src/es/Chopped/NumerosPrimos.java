package es.Chopped;

public class NumerosPrimos {

	public static void main(String[] args) {
		// buscar num primos hasta el 100
		
		numeros: //etiqueta al bucle
		for (int num = 1; num <= 100; num++) {
			// desde uno a 100 y va subiendo uno: todo num es primo salvo que se demuestre lo contrario
			
			boolean esPrimo = true;
			
			for (int divisor = 2; divisor < num; divisor++) {
				if (num % divisor == 0) {
					esPrimo = false;
					//break; //daría por finalizado el bucle de los divisores
					continue numeros; // avanza al siguiente número en vez de al siguiente divisor
				}
			}
			
				if (esPrimo) {
					System.out.println(num);
				}
		}
	}

}


