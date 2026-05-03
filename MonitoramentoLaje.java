import java.util.Scanner;

public class MonitoramentoLaje {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Definição de limites técnicos (em kN/m²)
        double cargaProjeto = 15.0;
        double limiteSeguranca = cargaProjeto * 0.8; // 80% da carga máxima

        System.out.println("=== Sistema SafeBuild: Monitoramento de Carga ===");
        System.out.print("Digite a leitura atual do sensor (kN/m²): ");
        double cargaAtual = scanner.nextDouble();

        // Tomada de decisão
        if (cargaAtual < limiteSeguranca) {
            System.out.println("Status: VERDE");
            System.out.println("Decisão: Operação normal.");
        
        } else if (cargaAtual <= cargaProjeto) {
            System.out.println("Status: AMARELO (ALERTA)");
            System.out.println("Decisão: Reduzir velocidade e evacuar pessoal não essencial.");
        
        } else {
            System.out.println("Status: VERMELHO (CRÍTICO)");
            System.out.println("Decisão: INTERROMPER IMEDIATAMENTE!");
        }

        // Alerta extremo
        if (cargaAtual > cargaProjeto * 1.2) {
            System.out.println("ALERTA CRÍTICO: Risco de colapso total. Evacuação imediata!");
        }

        scanner.close();
    }
}