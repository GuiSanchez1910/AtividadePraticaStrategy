import java.util.Scanner;

public class Batalha {
    private Personagem p1;
    private Personagem p2;
    private int turno = 1;
    private Scanner scanner = new Scanner(System.in);

    public Batalha(Personagem p1, Personagem p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public void iniciar() {
        System.out.println("A BATALHA COMEÇA!");
        System.out.println(p1.getNome() + " vs " + p2.getNome());
        System.out.println("------------------------------------");

        while (p1.estaVivo() && p2.estaVivo()) {
            System.out.println("\n===== TURNO " + turno + " =====");
            
            executarTurno(p1, p2);
            if (!p2.estaVivo()) break;

            System.out.println("---");

            executarTurno(p2, p1);
            if (!p1.estaVivo()) break;
            
            turno++;
            System.out.println("------------------------------------");
        }

        anunciarVencedor();
        scanner.close();
    }
    
    private void executarTurno(Personagem atacante, Personagem defensor) {
        System.out.println("É a vez de " + atacante.getNome());
        System.out.println(atacante);
        
        atacante.aplicarEfeitosDeStatus();
        if (!atacante.estaVivo()) return; 

        atacante.habilidadePassiva();
        
        if (atacante.temStatus("Atordoado")) {
            System.out.println(atacante.getNome() + " está atordoado e perde o turno!");
            atacante.removerStatus("Atordoado");
            return;
        }

        boolean acaoRealizada = false;
        while (!acaoRealizada) {
            System.out.println("Escolha sua ação:");
            System.out.println("1. Atacar");
            System.out.println("2. Trocar de Arma");
            System.out.print("Sua escolha: ");
            
            String escolha = scanner.nextLine();

            switch (escolha) {
                case "1":
                    atacante.atacar(defensor);
                    acaoRealizada = true;
                    break;
                case "2":
                    trocarArma(atacante);
                    acaoRealizada = true;
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
                    break;
            }
        }
    }
    
    private void trocarArma(Personagem personagem) {
        if (personagem.getInventarioDeArmas().size() <= 1) {
            System.out.println(personagem.getNome() + " não tem outras armas para equipar!");
            return;
        }
        
        personagem.listarInventario();
        System.out.print("Escolha o número da arma para equipar: ");
        
        try {
            int indiceArma = Integer.parseInt(scanner.nextLine()) - 1;
            personagem.equiparArma(indiceArma);
        } catch (NumberFormatException e) {
            System.out.println("Entrada inválida. A troca de arma falhou.");
        }
    }

    private void anunciarVencedor() {
        System.out.println("\n===== FIM DA BATALHA =====");
        if (p1.estaVivo()) {
            System.out.println(p1.getNome() + " é o grande vencedor!");
        } else if (p2.estaVivo()) {
            System.out.println(p2.getNome() + " é o grande vencedor!");
        } else {
            System.out.println("A batalha terminou em empate!");
        }
    }
}