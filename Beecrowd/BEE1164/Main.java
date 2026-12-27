import java.io.IOException;
import java.util.*;

public class Main {
 
    public static void main(String[] args) throws IOException {
 		Scanner entrada = new Scanner(System.in);
 		int quantidade = entrada.nextInt();

 		for(int i = 0; i < quantidade; i++){
 			int soma = 0, temp = entrada.nextInt();
 			for(int j = 1; j < temp; j++){
 				if(temp % j == 0 && j != temp){
 					soma += j;	
 				}
 			}
 			if(soma == temp)
 				System.out.printf("%d eh perfeito\n", temp);
 			else
 				System.out.printf("%d nao eh perfeito\n", temp); 					
 		}
    }
 
}
