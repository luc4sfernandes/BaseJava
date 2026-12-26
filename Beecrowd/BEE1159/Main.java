import java.io.IOException;
import java.util.Scanner; 

public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		int x;

		while(true){
			x = entrada.nextInt();

			if(x == 0)
				break;
				
			int soma, controle = 0, i;

			if(x % 2 == 0){
				soma = x;
				i = x + 1;
			} else {
				soma = x + 1;
				i = x + 2;				
			}
				
			while(controle < 4){
				if(i % 2 == 0){
					// System.out.printf("%d + %d: %d\n", soma, i, soma + i);
					soma += i;
					// System.out.println(controle);
					controle++;	
				}
				i++;		
			}
			System.out.println(soma);
		}
    }
 
}
