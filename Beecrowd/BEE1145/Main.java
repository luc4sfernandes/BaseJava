import java.io.IOException;
import java.util.Scanner; 
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		int temp = 0;

		BufferedReader X = new BufferedReader (new InputStreamReader(System.in));
		String[] numeros = X.readLine().split(" ");
		int x = Integer.parseInt(numeros[0]);
		int y = Integer.parseInt(numeros[1]);

		StringBuilder saida = new StringBuilder(y * 6);

		for(int i = 0; i < y; i++){		

			if(temp != x){
				saida.append(i + 1);
				temp++;				
			}

			if(temp == x || i + 1 == y){
				saida.append('\n');
				temp = 0;				
			} else {
				saida.append(' ');
			}
		}

		System.out.print(saida);
    }
}
