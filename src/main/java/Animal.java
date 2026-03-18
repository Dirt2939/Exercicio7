public class Animal {
    protected String nome;
    protected int idade;
    protected String tipo;

    public Animal() {
    }

    public Animal(String nome, int idade, String tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo;
    }

    public void emitirSom() {
        System.out.println("O animal esta emitindo um som");
    }

    public void emitirSom(String tipo) {
        if (tipo != null && tipo.equalsIgnoreCase("ave")) {
            System.out.println("Piu Piu");
        } else {
            System.out.println("O animal esta emitindo um som");
        }
    }

    public void brincar(String nome) {
        System.out.println("O " + nome + " esta brincando");
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
