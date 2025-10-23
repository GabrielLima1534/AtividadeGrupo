package ClasseAbstrata;


public class Guerreiro extends Personagem {

    public Guerreiro(String nome, String classe) {
        super(nome, classe);
    }

    @Override
    public void atacar() {
        System.out.println("Golpe de espada");
    }
}
