import java.util.*;

public class Main {
	public static void main(String[] args){
		Set<Integer> numeros = new HashSet<>();

		for(int i = 0; i < 100; i++)
			numeros.add(i);

		numeros.removeIf(numero -> numero % 2 != 0 );
		numeros.forEach(numero -> System.out.println(numero));	
	}
}
