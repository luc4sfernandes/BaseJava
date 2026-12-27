import java.io.*;
import java.util.*;

public class  ExemploIO {
	public static void main(String[] args){

		try{
			// Escrevendo em um arquivo
			FileWriter writer = new FileWriter("pastinha/meuArquivo.txt");
			writer.write("Olá, mundo!\n"); // Gravar

			writer.close(); // Fecha a conexão --> IMPORTARTE!!

			// Lendo de um arquivo
			FileReader reader = new FileReader("pastinha/meuArquivo.txt");
			
			int data = reader.read(); // Precisa fazer isso 1 vez para passar para o laço!!!
			List<Integer> lista = new ArrayList<>();
			
			while(data != -1){
				System.out.printf("%d --> %c\n", data, (char) data); // trasforma o numero em letra da tabela ASCII
				lista.add(data);
				data = reader.read(); // Ler
			}

			for(Integer i : lista){
				System.out.print((char) i.intValue());
			}

			reader.close();
				
		} catch (IOException e){
			System.out.println("Problemas IO: " + e.getMessage());
		}

	}
}
