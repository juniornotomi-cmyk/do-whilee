package vetor;
import java.util.Scanner;
public class ABC {

	    public static void main(String[] args) {

	        Scanner ler = new Scanner(System.in);

	        int[] A = new int[5];
	        int[] B = new int[5];
	        int[] C = new int[10];

	        // Leitura do vetor A
	        System.out.println("Digite os valores do vetor A:");
	        for (int i = 0; i < 5; i++) {
	            System.out.print("A[" + i + "] = ");
	            A[i] = ler.nextInt();
	            C[i] = A[i];
	        }

	        // Leitura do vetor B
	        System.out.println("\nDigite os valores do vetor B:");
	        for (int i = 0; i < 5; i++) {
	            System.out.print("B[" + i + "] = ");
	            B[i] = ler.nextInt();
	            C[i + 5] = B[i];
	        }

	        // Exibição do vetor A
	        System.out.print("\nVetor A: ");
	        for (int i = 0; i < 5; i++) {
	            System.out.print(A[i] + " ");
	        }

	        // Exibição do vetor B
	        System.out.print("\nVetor B: ");
	        for (int i = 0; i < 5; i++) {
	            System.out.print(B[i] + " ");
	        }

	        // Exibição do vetor C
	        System.out.print("\nVetor C: ");
	        for (int i = 0; i < 10; i++) {
	            System.out.print(C[i] + " ");
	        }
	    ler.close();
	    }
	}
