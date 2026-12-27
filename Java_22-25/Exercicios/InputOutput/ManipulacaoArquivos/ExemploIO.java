import java.nio.file.*;
import java.io.IOException;
 
public class ExemploIO {
	
    public static void main(String[] args) {
 		ManipulacaoArquivos manipulacaoArquivos = new ManipulacaoArquivos("Pasta/arquivo.txt", "Tops dos tops");
 		try {
 			manipulacaoArquivos.escreverNoArquivo();
 			System.out.println(manipulacaoArquivos.lerDoArquivo());
 			
 		} catch (IOException e){
 			System.out.println(e.getMessage());
 		}
    }
}
