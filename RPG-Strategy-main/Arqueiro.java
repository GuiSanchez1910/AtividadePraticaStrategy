import java.util.Random;

public class Arqueiro extends Personagem {
    private final Random random = new Random();
    private static final double CHANCE_ESQUIVA = 0.25;

    public Arqueiro(String nome) {
        super(nome, 8, 15, 7, 90, 80);
    }

    @Override
    public void receberDano(int dano) {
        if (random.nextDouble() <= CHANCE_ESQUIVA) {
            System.out.println(this.nome + " usa sua Esquiva e evita todo o dano do ataque!");
        } else {
            super.receberDano(dano);
        }
    }
}