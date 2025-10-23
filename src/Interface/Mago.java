package Interface;

public class Mago extends Personagem implements Elemento {
	
	private String elemento;

	public Mago(String nome, String classe, String elemento) {
		super(nome, classe);
		   this.elemento = elemento; // <- salva o valor recebido
    }

    public String getElemento() {
        return elemento;
    }
	@Override
	public void atacar() {
		super.atacar();
		System.out.println("Lançamento de magia");
	}

	  @Override
	  public void UsarElemento() {
		 System.out.println("Ataque elemental");
	  }
	
	

}
