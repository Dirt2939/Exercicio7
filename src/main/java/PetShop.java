public class PetShop {
    public static void main(String[] args) {
        Cachorro cachorro = new Cachorro();
        Gato gato = new Gato();

        cachorro.setNome("Rex");
        cachorro.setIdade(5);
        cachorro.setTipo("mamifero");
        cachorro.setRaca("Labrador");

        gato.setNome("Mimi");
        gato.setIdade(4);
        gato.setTipo("mamifero");
        gato.setCorPelagem("Preta");

        System.out.printf("Nome do cachorro: %s\nIdade do cachorro: %d\nTipo do cachorro: %s\nRaca do cachorro: %s\n",
                cachorro.getNome(), cachorro.getIdade(), cachorro.getTipo(), cachorro.getRaca());
        cachorro.emitirSom();
        cachorro.emitirSom("Au Au");
        cachorro.correr();

        System.out.printf("Nome do gato: %s\nIdade do gato: %d\nTipo do gato: %s\nCor da pelagem: %s\n",
                gato.getNome(), gato.getIdade(), gato.getTipo(), gato.getCorPelagem());
        gato.emitirSom();
        gato.subirEmArvore();

        cachorro.brincar(cachorro.getNome());
        gato.brincar(gato.getNome());

        gato.cacar();
        gato.cacar();
        System.out.println("Idade atualizada do gato: " + gato.getIdade());
    }
}
