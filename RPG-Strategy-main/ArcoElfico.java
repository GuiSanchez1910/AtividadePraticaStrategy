import java.util.Random;

public class ArcoElfico implements Arma {
    private final Random random = new Random();
    private static final double CHANCE_CRITICO = 0.20;
    private static final double MULTIPLICADOR_CRITICO = 1.5;

    @Override
    public void usar(Personagem atacante, Personagem alvo) {
        if (atacante.getDestreza() < 8) {
            System.out.println(atacante.getNome() + " não tem destreza suficiente para usar o Arco Élfico!");
            return;
        }
        if (atacante.getMana() < 15) {
            System.out.println(atacante.getNome() + " não tem mana suficiente para a Chuva de Flechas!");
            return;
        }

        atacante.gastarMana(15);

        int danoBase = 12;
        
        if (random.nextDouble() <= CHANCE_CRITICO) {
            danoBase *= MULTIPLICADOR_CRITICO;
            System.out.println("ACERTO CRÍTICO!");
        }

        System.out.println(atacante.getNome() + " dispara uma Chuva de Flechas em " + alvo.getNome() + ", causando " + danoBase + " de dano!");
        alvo.receberDano(danoBase);
    }

    @Override
    public String getDescricao() {
        return "Arco Élfico (Dano: 12, Custo Mana: 15, Efeito: Ataque em Área)";
    }
}