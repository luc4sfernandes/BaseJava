import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        int numero;
        StringBuilder saida = new StringBuilder();

        do {
            numero = Integer.parseInt(entrada.readLine());
            for (int i = 1; i <= numero; i++) {
                if (i > 1) saida.append(' ');
                saida.append(i);
            }

            if (numero != 0)
                saida.append('\n');

        } while (numero != 0);

        System.out.print(saida);
    }
}
