import java.util.Random;

public class EspadaLonga implements Arma {
    private final Random random = new Random();
    private static final double CHANCE_CRITICO = 0.15;
    private static final double MULTIPLICADOR_CRITICO = 2.0;

    @Override
    public void usar(Personagem atacante, Personagem alvo) {
        if (atacante.getForca() < 10) {
            System.out.println(atacante.getNome() + " não tem força suficiente para usar a Espada Longa!");
            return;
        }

        int danoBase = 15;
        
        if (random.nextDouble() <= CHANCE_CRITICO) {
            danoBase *= MULTIPLICADOR_CRITICO;
            System.out.println("ACERTO CRÍTICO!");
        }

        System.out.println(atacante.getNome() + " ataca " + alvo.getNome() + " com a Espada Longa, causando " + danoBase + " de dano!");
        alvo.receberDano(danoBase);

        if (random.nextDouble() <= 0.30) {
            System.out.println("Corte Profundo! " + alvo.getNome() + " está sangrando!");
            alvo.adicionarStatus(new StatusEffect("Sangramento", 3, 5));
        }
    }

    @Override
    public String getDescricao() {
        return "Espada Longa (Dano: 15, Efeito: 30% chance de Sangramento)";
    }
}