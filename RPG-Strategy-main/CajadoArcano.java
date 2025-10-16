public class CajadoArcano implements Arma {

    @Override
    public void usar(Personagem atacante, Personagem alvo) {

        if (atacante.getInteligencia() < 12) {
            System.out.println(atacante.getNome() + " não tem inteligência suficiente para usar o Cajado Arcano!");
            return;
        }
        if (atacante.getMana() < 25) {
            System.out.println(atacante.getNome() + " não tem mana suficiente!");
            return;
        }

        atacante.gastarMana(25);

        int danoBase = 8;
        System.out.println(atacante.getNome() + " conjura uma Bola de Fogo em " + alvo.getNome() + ", causando " + danoBase + " de dano!");
        alvo.receberDano(danoBase);

        System.out.println("Bola de Fogo! " + alvo.getNome() + " está queimando!");
        alvo.adicionarStatus(new StatusEffect("Queimadura", 2, 10));
    }

    @Override
    public String getDescricao() {
        return "Cajado Arcano (Dano: 8, Custo Mana: 25, Efeito: Queimadura)";
    }
}
