package vetor;
import java.util.Scanner;
public class primeiro {

	public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        String[] nomes = new String[5];

	        // solicite os nomes 
	        for (int i = 0; i < 5; i++) {
	            System.out.print("Digite o " + (i + 1) + "º nome: ");
	            nomes[i] = scanner.nextLine();
	        }

	        System.out.println("\n-- Nomes cadastrados --");
	        
	        // Apresenta os valores armazenados no vetor
	        for (int i = 0; i < nomes.length; i++) {
	            System.out.println("Nome " + (i + 1) + ": " + nomes[i]);
	        }
	    }
	}
