import java.io.IOException;
import java.util.Scanner;
 
public class Main {
 
    public static void main(String[] args) throws IOException {
 		double s = 1;

		for(int i = 2; i <= 100; i++){
			s +=  1.0 / i;
		}

		System.out.printf("%.2f\n", s);
    }
 
}
