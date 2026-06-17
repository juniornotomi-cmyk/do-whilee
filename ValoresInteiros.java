package vetor ;
import java.util.Scanner;
public class ValoresInteiros {

	    public static void main(String[] args) {

	        Scanner entrada = new Scanner(System.in);

	        int[] numeros = new int[5];
	        int soma = 0;

	        for (int i = 0; i < numeros.length; i++) {
	            System.out.print("Digite o " + (i + 1) + "º valor: ");
	            numeros[i] = entrada.nextInt();

	            soma += numeros[i];
	        }

	        if (soma > 30) {
	            System.out.println("A soma dos valores é: " + soma);
	        } else {
	            System.out.println("A soma é menor ou igual a 30.");
	        }
	    
	    }
	    }
