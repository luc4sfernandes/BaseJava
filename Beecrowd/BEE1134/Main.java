import java.io.IOException;
import java.util.Scanner; 

public class Main {
 
    public static void main(String[] args) throws IOException {
		Scanner entrada = new Scanner(System.in);
		int alcool = 0, gasolina = 0, diesel = 0;

		while(true){
			int temp = entrada.nextInt();

			if(temp == 1)
				alcool++;

			if(temp == 2)
				gasolina++;

			if(temp == 3)
				diesel++;

			if(temp == 4)
				break;						
		}

		System.out.println("MUITO OBRIGADO");
		System.out.printf("Alcool: %d\nGasolina: %d\nDiesel: %d\n", alcool, gasolina, diesel);
    }
 
}
