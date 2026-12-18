import java.util.*;

public class Main {
	public static void main(String[] args){
		List<String> minhaLista = new ArrayList<>();
		minhaLista.add("maça");
		minhaLista.add("banana");
		minhaLista.add("cereja");
		minhaLista.add("abacaxi");

		minhaLista.removeIf(s -> s.length() > 5);

		minhaLista.add(0, "uva");

		minhaLista.forEach(nome -> System.out.println(nome));
	}
}
