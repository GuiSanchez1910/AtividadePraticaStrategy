import java.util.Random;

public class MachadoDeGuerra implements Arma {

    private final Random random = new Random();
    
    @Override
    public void usar(Personagem atacante, Personagem alvo) {
        if (atacante.getForca() < 15) {
            System.out.println(atacante.getNome() + " não tem força suficiente para usar o Machado de Guerra!");
            return;
        }
        if (atacante.getMana() < 5) {
            System.out.println(atacante.getNome() + " não tem mana suficiente!");
            return;
        }

        atacante.gastarMana(5);

        int danoBase = 18;
        System.out.println(atacante.getNome() + " desfere um golpe esmagador em " + alvo.getNome() + " com o Machado de Guerra, causando " + danoBase + " de dano!");
        alvo.receberDano(danoBase);
        
        if (random.nextDouble() <= 0.25) {
            System.out.println("Golpe Esmagador! " + alvo.getNome() + " está atordoado!");
            alvo.adicionarStatus(new StatusEffect("Atordoado", 1, 0)); 
        }
    }

    @Override
    public String getDescricao() {
        return "Machado de Guerra (Dano: 18, Custo Mana: 5, Efeito: 25% chance de Atordoar)";
    }
}
