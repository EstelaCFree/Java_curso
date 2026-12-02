package cas.Estela;

public class IncrementosDecrementos {

	public static void main(String[] args) {
		// la clase que tiene este main es la clase principal
		
		// atajo para comentar bloque: ctrl shit C
		
		int numero = 6;
		numero++; // post-incremento
		++numero; // pre-incremento
		System.out.println(numero); // salen los dos igual
		
		// post-incremento con ejecución, primero asigna el valor y después incrementa
		// es decir, primero ha hecho numero2 = numero y luego a numero le ha sumado 1
		int numero2 = numero++;
		System.out.println(numero2);
		System.out.println(numero);
		
		// pre-incremento con ejecución, primero incrementa, luego asigna el valor
		int numero3 = ++numero;
		System.out.println(numero3);
		System.out.println(numero);
		
		// post-dcremento y pre-decremento funcionan igual pero restando
		numero--;
		--numero;

	}

}
