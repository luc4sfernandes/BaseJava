import java.io.IOException;
import java.util.Scanner;

public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		double media = 0, temp = 0;
		int i = 0;

		while(true){
			temp = entrada.nextInt();
			if(temp < 0)
				break;

			media += temp;
			i++;	
		}

		System.out.printf("%.2f\n", (media / i));
    }
 
}
