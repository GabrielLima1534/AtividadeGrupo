package Interface;

public class Personagem {
	
	public String nome;
	public String classe;
	public Personagem() {
		super();
	}
	public Personagem(String nome, String classe) {
		super();
		this.nome = nome;
		this.classe = classe;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getClasse() {
		return classe;
	}
	public void setClasse(String classe) {
		this.classe = classe;
	}
	
	public void atacar() {
		System.out.println("Ataque: ");
	}
	@Override
	public String toString() {
	    return nome + " - " + classe;
	}

	
	
	
	

}
