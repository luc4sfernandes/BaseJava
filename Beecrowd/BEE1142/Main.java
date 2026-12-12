import java.io.IOException;
import java.util.Scanner; 

public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		int qtd = 0, num = entrada.nextInt();

		for(int i = 0; i < num; i++){
			for(int j = 0; j < 3; j++){
				qtd++;
				System.out.printf("%d ", qtd);
			}

			System.out.printf("PUM\n");
			qtd += 1;
		}
    }
 
}
