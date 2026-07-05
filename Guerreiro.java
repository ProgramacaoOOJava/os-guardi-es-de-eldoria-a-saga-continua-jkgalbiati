public class Guerreiro extends Personagem {

    // Construtor que repassa os parâmetros para a superclasse
    public Guerreiro(String nome, int nivel, int pontosDeVida, double poderBase) {
        super(nome, "Guerreiro", nivel, pontosDeVida, poderBase);
    }

    // Método específico da subclasse
    public void usarHabilidade() {
        System.out.println(getNome() + " avança com um Golpe de Espada esmagador!");
    }
}