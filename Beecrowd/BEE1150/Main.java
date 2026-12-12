import java.io.IOException;
import java.util.Scanner; 

public class Main {
 
    public static void main(String[] args) throws IOException {
 		Scanner entrada = new Scanner(System.in);
 		int i = 2, z = 0, x = entrada.nextInt();

 		do {
 			z = entrada.nextInt();
 		} while( !(z > x) );

		int soma = x, temp = x + 1;
 		while(true){
 			soma += temp;
 			temp++;

 			if(soma > z)
 				break;
 			else
 				i++;	
 		}
 		System.out.println(i);
    }
}
