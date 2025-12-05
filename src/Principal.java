import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cofrinho cofrinho = new Cofrinho();

        int opcao;
        do {
            System.out.println("\n💰 === COFRINHO DIGITAL ===");
            System.out.println("1️⃣ - Inserir moeda");
            System.out.println("2️⃣ - Retirar moeda");
            System.out.println("3️⃣ - Listar moedas");
            System.out.println("0️⃣ - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.println("Escolha a moeda:");
                    System.out.println("1 - Real (R$)");
                    System.out.println("2 - Dólar (US$)");
                    System.out.println("3 - Euro (€)");
                    int tipo = sc.nextInt();

                    System.out.print("Informe o valor: ");
                    double valor = sc.nextDouble();

                    if (tipo == 1) cofrinho.adicionar(new Real(valor));
                    else if (tipo == 2) cofrinho.adicionar(new Dolar(valor));
                    else if (tipo == 3) cofrinho.adicionar(new Euro(valor));
                    else System.out.println("Moeda inválida!");
                    break;

                case 2:
                    System.out.print("Digite o valor da moeda que deseja remover: ");
                    double valorRemover = sc.nextDouble();

                    boolean removida = cofrinho.removerPorValor(valorRemover);

                    if (removida)
                        System.out.println("🗑️ Moeda removida!");
                    else
                        System.out.println("❌ Moeda não encontrada.");
                    break;

                case 3:
                    cofrinho.listar();
                    break;

                case 0:
                    System.out.println("👋 Saindo...");
                    break;

                default:
                    System.out.println("❗ Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
