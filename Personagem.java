import java.util.Objects;

public abstract class Personagem {
    private String nome;
    private String classe;
    private int nivel;
    private int pontosDeVida;
    private double poderBase;

    // Construtor completo
    public Personagem(String nome, String classe, int nivel, int pontosDeVida, double poderBase) {
        this.nome = nome;
        this.classe = classe;
        this.nivel = nivel;
        this.pontosDeVida = pontosDeVida;
        this.poderBase = poderBase;
    }

    // Método abstrato obrigatório para as subclasses
    public abstract void usarHabilidade();

    // Exibição clara e formatada dos atributos comuns
    public void exibirStatus() {
        System.out.println("Nome: " + nome);
        System.out.println("Classe: " + classe);
        System.out.println("Nível: " + nivel);
        System.out.println("Pontos de Vida: " + pontosDeVida);
        System.out.println("Poder Base: " + poderBase);
    }

    // Método protegido para incrementar o poder
    protected void atribuirBencao(double valor) {
        this.poderBase += valor;
    }

    // Getters para uso na classe principal e no instanceof
    public String getNome() { return nome; }
    public String getClasse() { return classe; }
    public int getNivel() { return nivel; }
    public double getPoderBase() { return poderBase; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Personagem that = (Personagem) o;
        return nivel == that.nivel && 
               pontosDeVida == that.pontosDeVida && 
               Double.compare(that.poderBase, poderBase) == 0 && 
               Objects.equals(nome, that.nome) && 
               Objects.equals(classe, that.classe);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nome, classe, nivel, pontosDeVida, poderBase);
    }
}