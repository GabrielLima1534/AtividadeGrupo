package ClasseAbstrata;


public class Main {
    public static void main(String[] args) {
    	
        // Criando personagens
        Guerreiro guerreiro = new Guerreiro("Cavaleiro Prateado", "Guerreiro");
        Mago magoFogo = new Mago("Mago das Chamas", "Mago", "Fogo");
        Mago magoAgua = new Mago("Mago das Marés", "Mago", "Água");

        // Guerreiro ataca
        System.out.println(guerreiro);
        guerreiro.atacar();

        System.out.println();

        // Mago Fogo ataca
        System.out.println(magoFogo);
        magoFogo.atacar();
        magoFogo.usarElemento();

        System.out.println();

        // Mago Água ataca
        System.out.println(magoAgua);
        magoAgua.atacar();
        magoAgua.usarElemento();
    }
}

