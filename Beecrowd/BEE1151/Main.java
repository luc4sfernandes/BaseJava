import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {
        Scanner entrada = new Scanner(System.in);
        int n = entrada.nextInt();

        long a = 0, b = 1;
        StringBuilder saida = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                saida.append(' ');
            }
            saida.append(a);
            long proximo = a + b;
            a = b;
            b = proximo;
        }

        System.out.println(saida);
    }
}
