public class StatusEffect {

    private String nome;
    private int duracao;
    private int danoPorTurno;

    public StatusEffect(String nome, int duracao, int danoPorTurno) {
        this.nome = nome;
        this.duracao = duracao;
        this.danoPorTurno = danoPorTurno;
    }

    public void aplicarEfeito(Personagem alvo) {
        if (duracao > 0) {
            System.out.println(alvo.getNome() + " sofre com " + nome + "! (-" + danoPorTurno + " de vida).");
            alvo.receberDano(danoPorTurno);
            duracao--;
        }
    }

    public boolean isFinalizado() {
        return duracao <= 0;
    }

    public String getNome() {
        return nome;
    }
}
