import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

class Main {
	static void main() {
		Scanner sc = new Scanner(System.in);
		String opcion;
		do {

			System.out.print("Ingrese una palabra, frase o numero: ");
			String s = sc.nextLine();

			// Se usan una pila y una cola para comparar la entrada en ambos sentidos.
            // Es decir se lee del primer caracter ingresado hasta el ultimo [FIFO], y del ultimo caracter ingresado hasta el primero [LIFO].

			Stack<Character> p = new Stack<>();
			Queue<Character> q = new LinkedList<>();

			// 'num' valida si todos los caracteres son numeros y 'sim' controla la simetria

			boolean num = true, sim = true;
			int n = 0;

			// Se recorre la cadena, ignorando espacios y cargando cada caracter en ambas estructuras.

			for (int i = 0; i < s.length(); i++) {

				// Se trabaja en minuscula para que la comparacion no dependa de mayusculas o minusculas.

				char c = Character.toLowerCase(s.charAt(i)); //Se convierte la cadena a minúsculas.

				if (c == ' ') {

					// Los espacios se omiten porque no cambian la forma del palindromo en caso de ser una frase.
					continue;

				}

				// Cada caracter valido se inserta en ambas estructuras para comparar ida y vuelta
				p.push(c);
				q.offer(c);
				n++;

				// Si aparece algun caracter que no sea numero, ya no se considera capicua
				if (c < '0' || c > '9') {

					num = false;

				}

			}

			// Si no quedo ningun caracter util, no tiene sentido hacer la comparacion

			if (n == 0) {
				sim = false;
			}

			// Se compara la pila con la cola para verificar si la lectura inversa coincide con la normal

			while (sim && !p.isEmpty()) {

				//Se usa pop para sacar el ultimo elemento de la pila y poll para sacar el primer elemento de la cola
				//y se comparan para determinar si son simetricas. Si no coinciden se marca como no simetrica.
				if (!p.pop().equals(q.poll())) { 
					sim = false;
				}

			}

			// Si coincide, se clasifica como capicúa cuando solo hay números, o como palíndromo en otro caso.
			if (sim) { //Entra si la entrada es simetrica

				if (num){

					// Si todos los caracteres son numeros, la secuencia se asigna como capicua.
					System.out.println("Es capicúa\n");

				} else {

					// Si hay letras o simbolos se asigna como palindromo.
					System.out.println("Es palíndromo\n");

				}

			} else { //Caso contrario de ser simetrico, lo cual lo convertiría a una entrada normal.

				System.out.println("No es palíndromo ni capicúa\n");

			}
			// Se pregunta al usuario si desea evaluar otra entrada o terminar el programa
			System.out.println("\nDeseas ingresar otra palabra, frase o numero? [Enter para si][0 para salir]");
			opcion = sc.nextLine();

		} while (!opcion.equals("0"));
	}

	/*
	 * Analisis de complejidad temporal (Big-O):
	 *
	 * Sea n la cantidad de caracteres de la entrada
	 *
	 * 	1) Recorrido para cargar pila y cola: O(n)
	 * 	2) Comparacion entre pila y cola: O(n)
	 *
	 * Justificacion:
	 * 	- En el primer recorrido, cada caracter se procesa una sola vez.
	 * 	- Las operaciones push, offer, pop y poll son O(1) en promedio.
	 * 	- En la comparacion, cada caracter almacenado se extrae y compara una sola vez.
	 * 	- No hay bucles anidados sobre n, solo recorridos secuenciales.
	 *
	 * En resumen se hacen dos recorridos lineales sobre la entrada.
	 * Por eso, el tiempo total crece de forma lineal: O(n).
	 *
	 * Complejidad temporal total: O(n)
	 *
	 * Complejidad espacial adicional:
	 * - Pila: O(n)
	 * - Cola: O(n)
	 * Total adicional: O(n)
	 */
}
