import java.util.Scanner;
import java.util.Random;
import java.util.ArrayList;

public class Jogo {

    // O método main é o único que o Java executa ao apertar "Play"
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        boolean continuar = true;
        ArrayList<Partida> historico = new ArrayList<>();
        int vitoriasJogador = 0;
        int vitoriasPC = 0;
        int empates = 0;

        while (continuar) {
            // 1. Declaramos a variável que será usada em toda a rodada
            String minhaJogada = ""; 

            System.out.println("Escolha: 1-Pedra, 2-Papel, 3-Tesoura ou 0-Sair");
            int escolha = leitor.nextInt();
            leitor.nextLine();

            if (escolha == 0) {
                continuar = false;
                System.out.println("Até a próxima!");
                // O "continue" pula o resto do código e volta para o teste do while
                continue; 
            } 
            
            // 2. O switch preenche a variável minhaJogada
            switch (escolha) {
                case 1: minhaJogada = "pedra"; break;
                case 2: minhaJogada = "papel"; break;
                case 3: minhaJogada = "tesoura"; break;
                default: minhaJogada = "inválida"; break;
            }

            // 3. Verificamos se a jogada é válida antes de prosseguir
            if (minhaJogada.equals("inválida")) {
                System.out.println("Opção incorreta! Tente novamente.");
            } else {
                String jogadaDoPC = sortearJogada();
                Partida p = new Partida();
                
                p.jogadaJogador = minhaJogada;
                p.jogadaOponente = jogadaDoPC;
                p.resultado = verificarVencedor(minhaJogada, jogadaDoPC);
                
                if (p.resultado.equals("Você venceu!")) {
                    vitoriasJogador++; 
                } else if (p.resultado.equals("Você perdeu!")) {
                    vitoriasPC++;
                } else {
                    empates++;
                }
                
                System.out.println("Você escolheu: " + minhaJogada);
                System.out.println("O PC escolheu: " + jogadaDoPC);
                System.out.println("\nResultado: " + p.resultado.toUpperCase() + "\n");
                
               
                historico.add(p);
                // Qual comando usamos para guardar o objeto 'p' dentro da nossa lista 'historico'?
            }
        }
        
        System.out.println("=== RESUMO DO DIA ===");
        for (Partida temp : historico) {
            System.out.println("Você: " + temp.jogadaJogador + " | PC: " + temp.jogadaOponente + " -> " + temp.resultado);
        }

        System.out.println("\n--- PLACAR FINAL ---");
        System.out.println("Suas vitórias: " + vitoriasJogador);
        System.out.println("Vitórias do PC: " + vitoriasPC);
        System.out.println("Empates: " + empates);
        
            leitor.close();
    }
    
    
        
    // Método para o PC escolher
    public static String sortearJogada() {
        Random gerador = new Random();
        int numero = gerador.nextInt(3);
        if (numero == 0) return "pedra";
        if (numero == 1) return "papel";
        return "tesoura";
    }

    // Método para decidir o resultado
    public static String verificarVencedor(String usuario, String computador) {
        if (usuario.equalsIgnoreCase(computador)) return "Empate!";
        
        if ((usuario.equalsIgnoreCase("pedra") && computador.equalsIgnoreCase("tesoura")) ||
            (usuario.equalsIgnoreCase("papel") && computador.equalsIgnoreCase("pedra")) ||
            (usuario.equalsIgnoreCase("tesoura") && computador.equalsIgnoreCase("papel"))) {
            return "Você venceu!";
        } else {
            return "Você perdeu!";
        }
    }
}