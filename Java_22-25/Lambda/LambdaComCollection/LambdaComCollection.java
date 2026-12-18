import java.util.*;

public class LambdaComCollection {
	public static void main(String[] args){
		List<Integer> listaDeNumeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		List<Integer> numerosPares = new ArrayList<>();

		listaDeNumeros.forEach( numero -> {
			if(numero % 2 == 0)
				numerosPares.add(numero);	
		} );

		numerosPares.forEach( (numero) -> System.out.println(numero) );
	}
}
