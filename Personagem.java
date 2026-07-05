import java.util.Objects;

public class Personagem {
    private String nome;
    private String classe;
    private int nivel;
    private int pontosDeVida;
    private double poderBase;

    // Construtor completo utilizando os setters para garantir a validação inicial
    public Personagem(String nome, String classe, int nivel, int pontosDeVida, double poderBase) {
        this.nome = nome;
        this.classe = classe;
        setNivel(nivel);
        setPontosDeVida(pontosDeVida);
        this.poderBase = poderBase;
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getClasse() { return classe; }
    public void setClasse(String classe) { this.classe = classe; }

    public int getNivel() { return nivel; }
    // Validação: Nível não pode ser negativo
    public void setNivel(int nivel) {
        if (nivel >= 0) {
            this.nivel = nivel;
        } else {
            System.out.println("Erro: O nível não pode ser negativo! Definido como 0.");
            this.nivel = 0;
        }
    }

    public int getPontosDeVida() { return pontosDeVida; }
    // Validação: Pontos de vida não podem ser negativos
    public void setPontosDeVida(int pontosDeVida) {
        if (pontosDeVida >= 0) {
            this.pontosDeVida = pontosDeVida;
        } else {
            System.out.println("Erro: Os pontos de vida não podem ser negativos! Definido como 0.");
            this.pontosDeVida = 0;
        }
    }

    public double getPoderBase() { return poderBase; }
    public void setPoderBase(double poderBase) { this.poderBase = poderBase; }

    public void usarHabilidade() {
        // Será sobrescrito pelas subclasses
    }

    // Sobrescrita do toString() para formatação legível
    @Override
    public String toString() {
        return "Nome: " + nome + "\n" +
               "Classe: " + classe + "\n" +
               "Nível: " + nivel + "\n" +
               "Pontos de Vida: " + pontosDeVida + "\n" +
               "Poder Base: " + poderBase;
    }

    // Sobrescrita do equals() baseada em Nome e Classe
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Personagem outro = (Personagem) obj;
        return Objects.equals(nome, outro.nome) && Objects.equals(classe, outro.classe);
    }

    // Sobrescrita do hashCode() consistente com o equals()
    @Override
    public int hashCode() {
        return Objects.hash(nome, classe);
    }
}