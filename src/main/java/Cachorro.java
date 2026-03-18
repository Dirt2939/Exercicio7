public class Cachorro extends Animal {
    private String raca;

    public Cachorro() {
    }

    public Cachorro(String nome, int idade, String tipo, String raca) {
        super(nome, idade, tipo);
        this.raca = raca;
    }

    public void emitirSom() {
        System.out.println("Au Au");
    }

    public void emitirSom(String som) {
        System.out.println(som);
    }

    public void correr() {
        System.out.println("O cachorro esta correndo");
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }
}
