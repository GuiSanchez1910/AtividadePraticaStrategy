public class Main {
    public static void main(String[] args) {
        System.out.println("#######################################");
        System.out.println("      INICIANDO SIMULAÇÃO DE RPG");
        System.out.println("#######################################\n");
                
        Personagem arqueiro = new Arqueiro("Arqueiro");
        Personagem Paladino = new Paladino("Paladino");

        ArcoElfico arco = new ArcoElfico();
        AdagaSombria adaga = new AdagaSombria();
        EspadaLonga espada = new EspadaLonga();
        CajadoArcano cajado = new CajadoArcano();
        LancaRelampago lanca = new LancaRelampago();

        System.out.println("Preparando os campeões para o novo cenário...");
        arqueiro.adicionarArmaAoInventario(arco);
        arqueiro.adicionarArmaAoInventario(adaga);
        
        Paladino.adicionarArmaAoInventario(espada);
        Paladino.adicionarArmaAoInventario(cajado);
        Paladino.adicionarArmaAoInventario(lanca); 

        arqueiro.equiparArma(0);
        Paladino.equiparArma(0);

        System.out.println("\nNOVA BATALHA NA ARENA!");
        Batalha novaArena = new Batalha(arqueiro, Paladino);
        novaArena.iniciar();
    }
}