import java.io.*;

public class  ExemploIO {
	public static void main(String[] args){

		try{
			// Escrevendo em um arquivo
			FileWriter writer = new FileWriter("meuArquivo.txt");
			writer.write("Olá, mundo!\n"); // Gravar

			writer.close(); // Fecha a conexão --> IMPORTARTE!!

			// Lendo de um arquivo
			FileReader reader = new FileReader("meuArquivo.txt");
			
			int data = reader.read(); // Precisa fazer isso 1 vez para passar para o laço!!!

			while(data != -1){
				System.out.print((char) data);
				data = reader.read(); // Ler
			}

			reader.close();
				
		} catch (IOException e){
			System.out.println("Problemas IO: " + e.getMessage());
		}

	}
}
