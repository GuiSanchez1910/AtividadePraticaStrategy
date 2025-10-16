public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 5, 7, 18, 70, 150);
    }
    
    @Override
    public void habilidadePassiva() {
        this.mana += 10;
        if (this.mana > this.manaMaxima) {
            this.mana = this.manaMaxima;
        }
        System.out.println(this.nome + " usa Regeneração de Mana e recupera 10 de mana.");
    }
}
