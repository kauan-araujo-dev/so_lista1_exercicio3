package so_lista1_exercicio3;

import java.util.Random;
import java.util.Scanner;

public class Control {
	public void paresMultiplosDez() {
		Scanner ler = new Scanner(System.in);
		int tamanho;
		do {
			System.out.println("Digite o tamanho do vetor: ");
			tamanho = ler.nextInt();
		}while(tamanho >= 100);
		int[] vetor = new int[tamanho];
		for (int i = 0; i < vetor.length; i++) {
			System.out.println("Digite o " + (i + 1) + "° valor do vetor: ");
			vetor[i] = ler.nextInt();
		}
		
		for (int i : vetor) {
			if(i %2 == 0 && i %10 == 0) {
				System.out.println(i);
			}
		}
		
		
		
		
	}
}
