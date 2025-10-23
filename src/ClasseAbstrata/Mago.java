package ClasseAbstrata;

public class Mago extends Personagem {
    
    private String elemento;

    public Mago(String nome, String classe, String elemento) {
        super(nome, classe);
        this.elemento = elemento; 
    }
    
    

    @Override
    public void atacar() {
        System.out.println("Lançamento de magia");
    }
    
    public void usarElemento() {
        System.out.println("Ataque de " + elemento);
    }
}
