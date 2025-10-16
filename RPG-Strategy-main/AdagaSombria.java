import java.util.Random;

public class AdagaSombria implements Arma {
    private final Random random = new Random();
    
    @Override
    public void usar(Personagem atacante, Personagem alvo) {
        if (atacante.getDestreza() < 12) {
            System.out.println(atacante.getNome() + " não tem destreza suficiente para usar a Adaga Sombria!");
            return;
        }
        if (atacante.getMana() < 10) {
            System.out.println(atacante.getNome() + " não tem mana suficiente para o Ataque Furtivo!");
            return;
        }
        
        atacante.gastarMana(10);
        
        int danoFinal = 10;
        System.out.println(atacante.getNome() + " tenta um Ataque Furtivo em " + alvo.getNome() + "...");

        if (random.nextDouble() <= 0.40) {
            System.out.println("...Sucesso! O alvo estava desprevenido! Dano triplicado!");
            danoFinal *= 3;
        } else {
            System.out.println("...O alvo percebeu o ataque! Dano normal.");
        }
        
        alvo.receberDano(danoFinal);
    }

    @Override
    public String getDescricao() {
        return "Adaga Sombria (Dano: 10, Custo Mana: 10, Efeito: Chance de Dano Triplo)";
    }
}