package ClasseAbstrata;

public abstract class Personagem {
	
	   protected String nome;
	    protected String classe;

	    public Personagem(String nome, String classe) {
	        this.nome = nome;
	        this.classe = classe;
	    }
	    


	 // Método obrigatório para todas as subclasses
	    public abstract void atacar();
	    

	    @Override
	    public String toString() {
	        return nome + " - " + classe;
	    }


}
