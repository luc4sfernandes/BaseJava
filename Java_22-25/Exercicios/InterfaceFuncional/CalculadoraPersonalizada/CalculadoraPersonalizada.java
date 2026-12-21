@FunctionalInterface
interface OperacaoMatematica {
	double executar(double a, double b);
}

public class CalculadoraPersonalizada {
	public static void main(String[] args){
		OperacaoMatematica potencia = (a, b) -> Math.pow(a, b);
		OperacaoMatematica raizQuadrada = (a, b) -> Math.sqrt(a + b);

		System.out.printf("Potencia: %.2f\nRaiz Quadrada: %.2f\n", potencia.executar(2, 3), raizQuadrada.executar(2, 3));
	}
}
