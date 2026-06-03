import java.util.ArrayList;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Funcionario> listaFuncionarios = new ArrayList<>();
        int opcao = 0;

        do {
            System.out.println("\nMenu da Empresa:");
            System.out.println("\n[1] Adicionar Gerente");
            System.out.println("[2] Adicionar Atendente");
            System.out.println("[3] Listar todos os Funcionários");
            System.out.println("[4] Mostrar Salário do Funcionário através do CPF");
            System.out.println("[5] Sair");
            System.out.print("\nDigite o Número de uma das Opções acima:");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o Nome do Gerente que deseja adicionar:");
                    String nomeG = scanner.nextLine();
                    System.out.print("Digite o CPF do Gerente que deseja adicionar:");
                    String cpfG = scanner.nextLine();
                    System.out.print("Digite o Salário Base do Gerente que deseja adicionar:");
                    double salarioG = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Digite a Data de Nascimento do Gerente que deseja adicionar:");
                    String dataG = scanner.nextLine();

                    listaFuncionarios.add(new Gerente(nomeG, cpfG, salarioG, dataG));
                    System.out.println("Gerente adicionado com Sucesso!");
                    break;

                case 2:
                    System.out.print("Digite o Nome do Atendente que deseja adicionar:");
                    String nomeA = scanner.nextLine();
                    System.out.print("Digite o CPF do Atendente que deseja adicionar:");
                    String cpfA = scanner.nextLine();
                    System.out.print("Digite o Salário Base do Atendente que deseja adicionar:");
                    double salarioA = scanner.nextDouble();
                    System.out.print("Digite a Comissão do Atendente que deseja adicionar:");
                    double comissaoA = scanner.nextDouble();
                    scanner.nextLine();
                    System.out.print("Digite a Data de Nascimento do Atendente que deseja adicionar:");
                    String dataA = scanner.nextLine();

                    listaFuncionarios.add(new Atendente(nomeA, cpfA, salarioA, dataA, comissaoA));
                    System.out.println("Atendente adicionado com sucesso!");
                    break;

                case 3:
                    if (listaFuncionarios.isEmpty()) {
                        System.out.println("Não há nenhum Funcionário Cadastrado no Sistema.");
                    } else {
                        System.out.println("\nLista de Funcionários:");
                        for (Funcionario f : listaFuncionarios) {
                            String tipo = f.getClass().getSimpleName();
                            System.out.println("[" + tipo + "] Nome: " + f.getNome() + " | CPF: " + f.getCpf() + " | Data de Nascimento: " + f.getDataNascimento());
                        }
                    }
                    break;

                case 4:
                    System.out.print("Digite o CPF do Funcionário: ");
                    String cpfBusca = scanner.nextLine();
                    boolean encontrado = false;

                    for (Funcionario f : listaFuncionarios) {
                        if (f.getCpf().equals(cpfBusca)) {
                            System.out.println("Funcionário: " + f.getNome());
                            System.out.printf("Salário Final: R$ %.2f\n", f.getSalario());
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("O Funcionário com o CPF informado não foi encontrado.");
                    }
                    break;

                case 5:
                    System.out.println("Encerrando o Sistema...");
                    break;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        } while (opcao != 5);

        scanner.close();
    }
}