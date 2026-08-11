package aula1;
import java.util.Map;
import java.util.HashMap;

public class Loja {

	public static void main(String[] args) {
		
		Map<String, Integer> notas = new HashMap<>();
		
		notas.put("Isadora!!!!", 5);
		notas.put("Alexsandro", 4);
		notas.put("Eduardo", 7);
		notas.put("Isadora", 10);
		
		System.out.println(notas.containsKey("Eduardo"));
		System.out.println(notas.get("Celso"));
		
		for (String a: notas.keySet()) {
			System.out.println("Aluno " + a + " nota: " + notas.get(a));
		}
	}

}
