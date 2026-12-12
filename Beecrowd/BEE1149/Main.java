import java.io.IOException;
import java.util.Scanner;

public class Main {
 
    public static void main(String[] args) throws IOException {
    	Scanner entrada = new Scanner(System.in);

    	int n = 0, a = entrada.nextInt();

		do {
			n = entrada.nextInt();
		} while( !(n > 0) ); 

		int soma = a, temp = a + 1;
		for(int i = 1; i < n; i++){
			soma += temp;
			temp++;
		}
			
		System.out.println(soma);
    }
} 
