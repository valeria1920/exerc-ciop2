import java.util.ArrayList;
import java.util.Scanner;

public class teste {
    public static void main(String[] args) {
        ArrayList<Funcionario> funcionario = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== MENU FUNCIONÁRIOS ===");
            System.out.println("1 - Adicionar Gerente");
            System.out.println("2 - Adicionar Atendente");
            System.out.println("3 - Listar todos os funcionários");
            System.out.println("4 - Mostrar salário de funcionário (buscar por CPF)");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome: ");
                    String nomeG = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpfG = sc.nextLine();
                    System.out.print("Salário base: ");
                    double salarioG = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Data de nascimento: ");
                    String dataG = sc.nextLine();

                    funcionario.add(new Gerente(nomeG, cpfG, salarioG, dataG));
                    System.out.println("Gerente adicionado com sucesso!");
                    break;

                case 2:
                    System.out.print("Nome: ");
                    String nomeA = sc.nextLine();
                    System.out.print("CPF: ");
                    String cpfA = sc.nextLine();
                    System.out.print("Salário base: ");
                    double salarioA = sc.nextDouble();
                    System.out.print("Comissão: ");
                    double comissaoA = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Data de nascimento: ");
                    String dataA = sc.nextLine();

                    funcionario.add(new Atendente(nomeA, cpfA, salarioA, dataA, comissaoA));
                    System.out.println("Atendente adicionado com sucesso!");
                    break;

                case 3:
                    System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");
                    for (Funcionario f : funcionario) {
                        System.out.println(f);
                    }
                    break;

                case 4:
                    System.out.print("Digite o CPF do funcionário: ");
                    String cpfBusca = sc.nextLine();
                    boolean encontrado = false;
                    for (Funcionario f : funcionario) {
                        if (f.getCPF().equals(cpfBusca)) {
                            System.out.println("Salário de " + f.nome + ": R$" + String.format("%.2f", f.getSalario()));
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("Funcionário não encontrado!");
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
                    break;
            }
        } while (opcao != 0);

        sc.close();
    }
}
