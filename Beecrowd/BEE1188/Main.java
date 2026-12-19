// x > 6 | y > 5 && x < y 
// -> 5 - 1 <__> 7 + 1 ate 5 -> 0 e 7 -> 11 

import java.io.IOException;
import java.util.*; 

public class Main {
 
    public static void main(String[] args) throws IOException {
 		Scanner entrada = new Scanner(System.in);
		double[][] matriz = new double[12][12];
		double total = 0;
		String letra = entrada.nextLine();

		for(int i = 0; i < 12; i++){
			for(int j = 0; j < 12; j++){
				matriz[i][j] = entrada.nextDouble();
			}
		}

		int esquerda = 5, direita = 7;
		for(int x = 7; x < 12; x++){
			for(int y = 0; y < 12; y++){
				if(y >= esquerda && y < direita){
					total += matriz[x][y];
				}
			}
			esquerda--;
			direita++;
		}

		if(letra.contains("S"))
			System.out.printf("%.1f\n", total);

		if(letra.contains("M"))
			System.out.printf("%.1f\n", total / 30);		
    }
 
}
