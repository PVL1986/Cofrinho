package empresa;
import java.util.Scanner;
import empresa.Cofrinho;
import empresa.Moeda;
import empresa.Dolar;
import empresa.Euro;
import empresa.Real;

public class Main {
    public static void main(String[] args) {
        Cofrinho cofrinho = new Cofrinho();
        Scanner scanner = new Scanner(System.in);

        int opcao;
        do {
            System.out.println("\nMenu:");
            System.out.println("1. Adicionar moeda");
            System.out.println("2. Remover moeda");
            System.out.println("3. Listar moedas");
            System.out.println("4. Calcular total em Reais");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o tipo de moeda (1- Dólar, 2- Euro, 3- Real): ");
                    int tipo = scanner.nextInt();
                    System.out.print("Digite o valor da moeda: ");
                    double valor = scanner.nextDouble(); 

                    Moeda moeda = null;
                    switch (tipo) {   // achei mais facil usar essa opção
                        case 1: // achei mais viavel usar assim
                            moeda = new Dolar(valor);
                            break;
                        case 2:
                            moeda = new Euro(valor);
                            break;
                        case 3:
                            moeda = new Real(valor);
                            break;
                        default:
                            System.out.println("Tipo de moeda inválido!");
                    }

                    if (moeda != null) {
                        cofrinho.adicionarMoeda(moeda);
                        System.out.println("Moeda adicionada!");
                    }
                    break;

                case 2:
                    System.out.println("Digite o valor da moeda para remover: ");
                    double valorRemover = scanner.nextDouble();
                    Moeda moedaRemover = null;

                    for (Moeda m : cofrinho.getMoedas()) {
                        if (Double.compare(m.getValor(), valorRemover) == 0) {
                            moedaRemover = m;
                            break;
                        }
                    }

                    if (moedaRemover != null) {
                        cofrinho.removerMoeda(moedaRemover);
                        System.out.println("Moeda removida!");
                    } else {
                        System.out.println("Moeda não encontrada!");
                    }
                    break;

                case 3:
                    cofrinho.listarMoedas();
                    break;

                case 4:
                    System.out.printf("Total em reais: %.2f\n", cofrinho.calcularTotalEmReais());
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 5);

        scanner.close();
    }
}
