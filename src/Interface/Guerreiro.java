package Interface;

public class Guerreiro extends Personagem {
	
	public Guerreiro(String nome, String classe) {
		super(nome, classe);
		}

	@Override
	public void atacar() {
		super.atacar();
		System.out.println("golpe de espada");
	}
	
	
	

}
