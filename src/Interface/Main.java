package Interface;

public class Main {

	public static void main(String[] args) {
		
		Mago mago = new Mago("Mago do raio","Mago", "raio");
		Guerreiro guerreiro = new Guerreiro("Cavaleiro prateado", "Guerreiro");
		
		System.out.println(guerreiro);
		guerreiro.atacar();
		
		System.out.println("");
		
		System.out.println(mago);
		mago.atacar();
		mago.UsarElemento();
		System.out.println("Elemento " + mago.getElemento());
		
		
		

	}

}
