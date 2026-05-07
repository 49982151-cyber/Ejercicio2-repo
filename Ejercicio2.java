package Ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner entrada = new Scanner(System.in);

		// TODO Auto-generated method stub
		double random = Math.random();
		int numSecreto = (int) (random * 10);
		int cantIntentos = 5;

		System.out.println("Ingrese un numero: ");
		int numeroIngresado = entrada.nextInt();

		while (cantIntentos <= 5 && cantIntentos >= 0) {
			if (numSecreto < numeroIngresado) {
				System.out.println("El número secreto es menor");
				System.out.println("quedan" + cantIntentos + "");
				numeroIngresado = entrada.nextInt();
				cantIntentos--;

			} else if (numSecreto > numeroIngresado) {
				System.out.println("El número secreto es mayor");
				System.out.println("quedan" + cantIntentos + "");
				System.out.println("Ingrese un numero del 1 al 50");
				numeroIngresado = entrada.nextInt();
				cantIntentos--;

			} else {
				
				break;
			}
		}

		if (cantIntentos > 0) {
			System.out.println("¡Hackeo exitoso! Adivinaste en "+cantIntentos+" intentos");
		} else {
			System.out.println("Sistema bloqueado. El código era: "+numSecreto);
		}

	}

}
