import java.io.IOException;
import java.util.Scanner;
 
public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);

		int num = entrada.nextInt();
		for(int i = 0; i < num; i++){
			int x = entrada.nextInt();
			int y = entrada.nextInt();
			int media = 0;

			for(int contador = 0, j = x; true; j++){

				if(j % 2 != 0){
					System.out.printf("%d + %d: ", media, j);
					media += j;
					System.out.println(media);
					contador++;
				}

				if(contador >= y){
					break;
				}
			}

			System.out.println(media);
		}
    }
 
}
