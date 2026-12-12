import java.io.IOException;
import java.util.Scanner;
 
public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		int num = entrada.nextInt();

		for(int i = 0; i < num; i++){

			int temp = i + 1;
			System.out.printf("%d ", temp);			

			temp = (i + 1) * temp;
			System.out.printf("%d ", temp);

			temp = (i + 1) * temp;
			System.out.printf("%d\n", temp);

			temp = i + 1;
			System.out.printf("%d ", temp);			

			temp = (i + 1) * temp;
			System.out.printf("%d ", temp + 1);

			temp = (i + 1) * temp;
			System.out.printf("%d\n", temp + 1);
			
		}
    }
 
}
