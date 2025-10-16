import java.util.Random;

public class LancaRelampago implements Arma {
    private final Random random = new Random();

    @Override
    public void usar(Personagem atacante, Personagem alvo) {
        if (atacante.getDestreza() < 10) {
            System.out.println(atacante.getNome() + " não tem destreza suficiente para manejar a Lança Relâmpago");
            return;
        }
        if (atacante.getMana() < 12) {
            System.out.println(atacante.getNome() + " não tem mana para energizar a lança!");
            return;
        }

        atacante.gastarMana(12);

        int danoBase = 14;
        System.out.println(atacante.getNome() + " ataca " + alvo.getNome() + " com a Lança Relâmpago, causando " + danoBase + " de dano elétrico!");
        alvo.receberDano(danoBase);
        
        if (random.nextDouble() <= 0.50) {
            System.out.println("Relâmpago Bifurcado! Um raio extra atinge o alvo!");
            int danoExtra = 7;
            alvo.receberDano(danoExtra);
        }
    }

    @Override
    public String getDescricao() {
        return "Lança Relâmpago (Dano: 14, Custo Mana: 12, Efeito: 50% chance de um raio extra)";
    }
}