package vetor;

import java.util.ArrayList;
import java.util.Arrays;

public class teste3 {

	public static void main(String[] args) {
		String[] disciplinas = {"Matemática", "Filosofia", "História", "Física"};
		ArrayList<String> novaListas = new ArrayList<String>(Arrays.asList(disciplinas));
		novaListas.add("Geografia");
		novaListas.add("Língua Portuguesa");
		
		for (String i: novaListas)
		{
			System.out.println("Disciplinas: " + i);
		}
	}
	}

