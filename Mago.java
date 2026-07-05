public class Mago extends Personagem {

    // Construtor que repassa os parâmetros para a superclasse
    public Mago(String nome, int nivel, int pontosDeVida, double poderBase) {
        super(nome, "Mago", nivel, pontosDeVida, poderBase);
    }

    // Método específico da subclasse
    public void usarHabilidade() {
        System.out.println(getNome() + " conjura uma bola de fogo devastadora!");
    }
}