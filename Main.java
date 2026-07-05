import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== BEM-VINDOS AO REINO DE ELDORIA ===");
        System.out.println();

        // Lista polimórfica que armazena referências da superclasse abstract
        ArrayList<Personagem> herois = new ArrayList<>();

        // Cadastro de múltiplos personagens (2 Magos e 2 Guerreiros)
        Mago m1 = new Mago("Eldoran", 7, 60, 18.0);
        Mago m2 = new Mago("Eldoran", 7, 60, 18.0); // Cópia idêntica para testar o equals
        Guerreiro g1 = new Guerreiro("Arthemis", 5, 80, 12.5);
        Guerreiro g2 = new Guerreiro("Ragnar", 6, 95, 15.0);

        herois.add(m1);
        herois.add(m2);
        herois.add(g1);
        herois.add(g2);

        int contador = 1;

        // Iteração sobre a lista demonstrando polimorfismo dinâmico
        for (Personagem heroi : herois) {
            System.out.println("--- Herói " + contador + " ---");
            heroi.exibirStatus();
            
            // Vinculação dinâmica do método usarHabilidade()
            heroi.usarHabilidade();

            // Verificação de tipos em tempo de execução usando o operador instanceof
            if (heroi instanceof Auditavel) {
                // Casting explícito seguro para invocar métodos específicos da Interface
                Auditavel auditavel = (Auditavel) heroi;
                auditavel.registrarAcao("Conjurou bola de fogo");
                auditavel.auditarAcoes();
            }

            // Casting explícito seguro de volta para Personagem para invocar o método protegido
            // Aplicando uma bênção arbitrária baseada na verificação de tipo
            if (heroi instanceof Mago) {
                heroi.atribuirBencao(2.0);
                System.out.println("Novo poder base após bênção: " + heroi.getPoderBase());
                System.out.println("O personagem " + heroi.getNome() + " é um Mago de nível " + heroi.getNivel() + ".");
            } else if (heroi instanceof Guerreiro) {
                heroi.atribuirBencao(1.5);
                System.out.println("Novo poder base após bênção: " + heroi.getPoderBase());
            }

            System.out.println();
            contador++;
        }

        System.out.println("--- Seção de Comparações (Via Método equals) ---");
        // Comparação entre objetos diferentes
        if (m1.equals(g1)) {
            System.out.println("Comparação: " + m1.getNome() + " e " + g1.getNome() + " são iguais.");
        } else {
            System.out.println("Comparação: " + m1.getNome() + " e " + g1.getNome() + " são diferentes.");
        }

        // Comparação estrutural entre objetos idênticos
        if (m1.equals(m2)) {
            System.out.println("Comparação: O Mago " + m1.getNome() + " (Herói 1) e o Mago " + m2.getNome() + " (Herói 2) possuem os mesmos atributos estruturais.");
        }
    }
}