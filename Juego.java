import java.util.Scanner;
import java.util.Random;

public class Juego {
	public static void main (String [] args) {

		Random random = new Random();
		Scanner entrada = new Scanner(System.in);
		int opcion;
		int NumEscogido;

        do{
		System.out.println("ADIVINA EL NUMERO");
		System.out.println("Escoje un Modo");
		System.out.println("1 ------- Modo Facil (0-3)");
		System.out.println("2 ------- Modo Normal (0-10)");
		System.out.println("3 ------- Modo Dificil (0-20)");
		System.out.println("4 ------- Salir");
		opcion=entrada.nextInt();


		
			switch(opcion) {
			case 1:
				int Facil = random.nextInt(4);
				System.out.println("Cual numero crees que es?");
				NumEscogido = entrada.nextInt();

				if(NumEscogido == Facil) {
					System.out.println("Correcto, el numero es: " + Facil);
				} else {
					System.out.println("Fallaste, el numero es: " + Facil);
				}
				break;

			case 2:
				int Normal = random.nextInt(11);
				System.out.println("Cual numero crees que es?");
				NumEscogido = entrada.nextInt();

				if(NumEscogido == Normal) {
					System.out.println("Correcto, el numero es: " + Normal);
				} else {
					System.out.println("Fallaste, el numero es: " + Normal);
				}
				break;

			case 3:
				int Dificil = random.nextInt(21);
				System.out.println("Cual numero crees que es?");
				NumEscogido = entrada.nextInt();

				if(NumEscogido == Dificil) {
					System.out.println("Correcto, el numero es: " + Dificil);
				} else {
					System.out.println("Fallaste, el numero es: " + Dificil);
				}
				break;

			case 4:
				break;

			default:
				System.out.println("Escoje una ocpion Valida");

			}
		}while(opcion != 4);  
	}
}