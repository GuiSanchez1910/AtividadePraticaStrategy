import java.util.ArrayList;
import java.util.List;

public abstract class Personagem {
    protected String nome;
    protected int forca, destreza, inteligencia;
    protected int vida, vidaMaxima;
    protected int mana, manaMaxima;
    
    private Arma armaEquipada;
    private List<StatusEffect> statusEffects = new ArrayList<>();
    
    private List<Arma> inventarioDeArmas = new ArrayList<>();

    public Personagem(String nome, int forca, int destreza, int inteligencia, int vida, int mana) {
        this.nome = nome;
        this.forca = forca;
        this.destreza = destreza;
        this.inteligencia = inteligencia;
        this.vidaMaxima = vida;
        this.vida = vida;
        this.manaMaxima = mana;
        this.mana = mana;
    }
    
    public void atacar(Personagem alvo) {
        if (this.armaEquipada != null) {
            this.armaEquipada.usar(this, alvo);
        } else {
            System.out.println(this.nome + " está desarmado e não pode atacar!");
        }
    }

    public void equiparArma(int indiceDoInventario) {
        if (indiceDoInventario >= 0 && indiceDoInventario < inventarioDeArmas.size()) {
            this.armaEquipada = inventarioDeArmas.get(indiceDoInventario);
            System.out.println(this.nome + " equipou: " + armaEquipada.getDescricao());
        } else {
            System.out.println("Opção de arma inválida!");
        }
    }
    
    public void adicionarArmaAoInventario(Arma arma) {
        this.inventarioDeArmas.add(arma);
    }
    
    public void listarInventario() {
        System.out.println("--- Inventário de " + this.nome + " ---");
        if (inventarioDeArmas.isEmpty()) {
            System.out.println("Nenhuma arma no inventário.");
            return;
        }
        for (int i = 0; i < inventarioDeArmas.size(); i++) {
            String equipado = (inventarioDeArmas.get(i) == this.armaEquipada) ? " [E]" : "";
            System.out.println((i + 1) + ". " + inventarioDeArmas.get(i).getDescricao() + equipado);
        }
        System.out.println("---------------------------------");
    }

    public List<Arma> getInventarioDeArmas() {
        return inventarioDeArmas;
    }

    public void receberDano(int dano) {
        this.vida -= dano;
        if (this.vida < 0) {
            this.vida = 0;
        }
        System.out.println(this.nome + " recebeu " + dano + " de dano. Vida restante: " + this.vida);
    }

    public void adicionarStatus(StatusEffect efeito) {
        this.statusEffects.add(efeito);
    }
    
    public void aplicarEfeitosDeStatus() {
        for (StatusEffect efeito : new ArrayList<>(statusEffects)) {
            efeito.aplicarEfeito(this);
            if (efeito.isFinalizado()) {
                statusEffects.remove(efeito);
                System.out.println("O efeito " + efeito.getNome() + " em " + this.nome + " terminou.");
            }
        }
    }

    public boolean temStatus(String nomeDoStatus) {
        return statusEffects.stream().anyMatch(effect -> effect.getNome().equalsIgnoreCase(nomeDoStatus));
    }

    public void removerStatus(String nomeDoStatus) {
        statusEffects.removeIf(effect -> effect.getNome().equalsIgnoreCase(nomeDoStatus));
    }

    public boolean estaVivo() {
        return this.vida > 0;
    }
    
    public void gastarMana(int custo) {
        this.mana -= custo;
    }

    public void curar(int quantidade) {
    this.vida += quantidade;
    if (this.vida > this.vidaMaxima) {
        this.vida = this.vidaMaxima;
    }
    System.out.println(this.nome + " se curou em " + quantidade + " pontos. Vida atual: " + this.vida);
}
    
    public void habilidadePassiva() {}
    
    public String getNome() { return nome; }
    public int getForca() { return forca; }
    public int getDestreza() { return destreza; }
    public int getInteligencia() { return inteligencia; }
    public int getMana() { return mana; }
    public int getVida() { return vida; }
    
    @Override
    public String toString() {
        return String.format("%s (Vida: %d/%d, Mana: %d/%d)", nome, vida, vidaMaxima, mana, manaMaxima);
    }
}