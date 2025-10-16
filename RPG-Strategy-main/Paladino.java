public class Paladino extends Personagem {

    public Paladino(String nome) {
        super(nome, 12, 6, 13, 110, 70);
    }

    @Override
    public void habilidadePassiva() {
        System.out.println(this.nome + " é abençoado pela Luz!");
        this.curar(5);
    }
}