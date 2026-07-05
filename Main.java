public class Main {
    public static void main(String[] args) {
        // Criando os dois personagens programaticamente
        Mago mago = new Mago("Eldoran", 7, 60, 18.0);
        Guerreiro guerreiro = new Guerreiro("Ragnar", 5, 90, 15.5);

        // Exibindo os dados do Mago usando toString() e chamando sua habilidade
        System.out.println("--- Dados do Personagem ---");
        System.out.println(mago.toString());
        mago.usarHabilidade();
        System.out.println();

        // Exibindo os dados do Guerreiro usando toString() e chamando sua habilidade
        System.out.println("--- Dados do Personagem ---");
        System.out.println(guerreiro.toString());
        guerreiro.usarHabilidade();
    }
}