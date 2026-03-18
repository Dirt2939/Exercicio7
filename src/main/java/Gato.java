public class Gato extends Animal {
    private String corPelagem;

    public Gato() {
    }

    public Gato(String nome, int idade, String tipo, String corPelagem) {
        super(nome, idade, tipo);
        this.corPelagem = corPelagem;
    }

    public void emitirSom() {
        System.out.println("Miau");
    }

    public void subirEmArvore() {
        System.out.println("O gato subiu na arvore");
    }

    public void cacar() {
        idade--;
    }

    public String getCorPelagem() {
        return corPelagem;
    }

    public void setCorPelagem(String corPelagem) {
        this.corPelagem = corPelagem;
    }
}
