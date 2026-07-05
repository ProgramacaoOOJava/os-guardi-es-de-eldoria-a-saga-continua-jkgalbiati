import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Criando a lista (ArrayList) conforme as instruções do nível Aventureiro
        ArrayList<Personagem> herois = new ArrayList<>();

        // Adicionando dois magos e dois guerreiros à lista
        herois.add(new Mago("Eldoran", 7, 60, 18.0));
        herois.add(new Mago("Aria", 6, 55, 20.0));
        herois.add(new Guerreiro("Arthemis", 5, 80, 12.5));
        herois.add(new Guerreiro("Ragnar", 8, 95, 16.0));

        // Percorrendo a lista com um laço for
        for (Personagem heroi : herois) {
            System.out.println(heroi.toString());
            heroi.usarHabilidade();

            // Verificação dinâmica com instanceof
            if (heroi instanceof Mago) {
                System.out.println("O personagem " + heroi.getNome() + " é um Mago de nível " + heroi.getNivel() + ".");
            } else if (heroi instanceof Guerreiro) {
                System.out.println("O personagem " + heroi.getNome() + " é um Guerreiro de nível " + heroi.getNivel() + ".");
            }
            System.out.println("----------------------------------------");
        }

        // Demonstração de comparação entre heróis usando equals()
        System.out.println("Comparando heróis:");
        Personagem dubleEldoran = new Mago("Eldoran", 1, 10, 5.0); // Mesmo nome e classe, mas outros atributos
        
        System.out.print("Eldoran original vs Dublê de Eldoran: ");
        if (herois.get(0).equals(dubleEldoran)) {
            System.out.println("São iguais (mesmo nome e classe).");
        } else {
            System.out.println("São diferentes.");
        }

        System.out.print("Eldoran vs Arthemis: ");
        if (herois.get(0).equals(herois.get(2))) {
            System.out.println("São iguais.");
        } else {
            System.out.println("Comparando, " + herois.get(0).getNome() + " e " + herois.get(2).getNome() + " são diferentes.");
        }
    }
}