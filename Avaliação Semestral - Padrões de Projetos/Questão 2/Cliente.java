public class Cliente {

    private String nome;
    private double patrimonio;
    private int idade;
    private int experiencia;

    public Cliente(String nome, double patrimonio, int idade, int experiencia) {
        this.nome = nome;
        this.patrimonio = patrimonio;
        this.idade = idade;
        this.experiencia = experiencia;
    }

    public String getNome() { return nome; }
    public double getPatrimonio() { return patrimonio; }
    public int getIdade() { return idade; }
    public int getExperiencia() { return experiencia; }
}
