import java.nio.file.*;
import java.io.IOException;

public class ManipulacaoArquivos {
	String nomeArquivo, conteudo;
	Path path;

	ManipulacaoArquivos(String nomeArquivo, String conteudo){
		this.nomeArquivo = nomeArquivo;
		this.conteudo = conteudo;
	}
	
	void escreverNoArquivo() throws IOException {
		path = Paths.get(nomeArquivo);
		Files.write(path, conteudo.getBytes());
	}

	String lerDoArquivo() throws IOException{
		byte[] bytes = Files.readAllBytes(path);
		String content = new String(bytes);

		return content;		
	}

}
