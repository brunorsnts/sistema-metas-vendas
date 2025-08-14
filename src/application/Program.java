package application;

import db.DbException;
import db.GerenciadorVendas;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Classe principal da aplicação. Responsável por exibir o menu interativo para o usuário
 * e orquestrar as chamadas para as funcionalidades de gerenciamento de vendas.
 *
 * @author brunorsnts
 * @version 1.0
 * @since 2025-08-14
 */
public class Program {

    /**
     * Método de entrada da aplicação. Inicia o loop do menu e gerencia a
     * interação com o usuário, tratando as opções e possíveis erros de entrada.
     * @param args Argumentos da linha de comando (não utilizados nesta aplicação).
     */
    public static void main(String[] args) {
        // --- Inicialização de variáveis e objetos ---
        Scanner sc = new Scanner(System.in);
        GerenciadorVendas gerenciador = new GerenciadorVendas();
        int opcao = 0;

        // O loop 'do-while' garante que o menu seja exibido pelo menos uma vez
        // e continue executando até que o usuário escolha a opção de sair (7).
        do {
            exibirMenu();
            try {
                opcao = sc.nextInt();
                // Limpeza de buffer do scanner. Após ler um número com nextInt(), a "quebra de linha"
                // (quando apertamos Enter) permanece no buffer. sc.nextLine() consome essa quebra
                // de linha para evitar problemas nas próximas leituras de texto (sc.nextLine()).
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        adicionarVendedor(sc, gerenciador);
                        break;
                    case 2:
                        atualizarVendedor(sc, gerenciador);
                        break;
                    case 3:
                        excluirVendedor(sc, gerenciador);
                        break;
                    case 4:
                        registrarVenda(sc, gerenciador);
                        break;
                    case 5:
                        definirMeta(sc, gerenciador);
                        break;
                    case 6:
                        gerarRelatorioVendedor(sc, gerenciador);
                        break;
                    case 7:
                        System.out.println("Saindo do sistema... Até logo!");
                        break;
                    default:
                        System.out.println("Opção inválida! Por favor, tente novamente.");
                        break;
                }

                // Pausa para o usuário poder ler a mensagem de resultado antes do menu aparecer novamente.
                if (opcao != 7) {
                    System.out.println("\nPressione Enter para continuar...");
                    sc.nextLine();
                }

            } catch (InputMismatchException e) {
                System.out.println("\nErro: Entrada inválida. Por favor, digite um número correspondente à opção do menu.");
                sc.next(); // Limpa o buffer do scanner do valor inválido para evitar um loop infinito.
                opcao = 0; // Reseta a opção para garantir que o loop continue.
            }

        } while (opcao != 7);

        sc.close();
    }

    /**
     * Exibe o menu principal de opções no console.
     */
    private static void exibirMenu() {
        System.out.println("\n--- SISTEMA DE CONTROLE DE METAS ---");
        System.out.println("1. Adicionar Vendedor");
        System.out.println("2. Atualizar Vendedor");
        System.out.println("3. Excluir Vendedor");
        System.out.println("4. Registrar Venda");
        System.out.println("5. Definir Meta");
        System.out.println("6. Gerar Relatório de Vendedor");
        System.out.println("7. Sair");
        System.out.print("Escolha uma opção: ");
    }

    /**
     * Solicita os dados de um novo vendedor e chama o gerenciador para adicioná-lo.
     * @param sc Objeto Scanner para ler a entrada do usuário.
     * @param gerenciador Objeto GerenciadorVendas para acessar a lógica de banco de dados.
     */
    private static void adicionarVendedor(Scanner sc, GerenciadorVendas gerenciador) {
        System.out.println("\n--- Adicionar Novo Vendedor ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        gerenciador.adicionarVendedor(nome, email);
    }

    /**
     * Solicita o ID de um vendedor e os novos dados para atualizá-lo.
     * @param sc Objeto Scanner para ler a entrada do usuário.
     * @param gerenciador Objeto GerenciadorVendas para acessar a lógica de banco de dados.
     */
    private static void atualizarVendedor(Scanner sc, GerenciadorVendas gerenciador) {
        System.out.println("\n--- Atualizar Vendedor ---");
        System.out.print("Digite o ID do vendedor a ser atualizado: ");
        int id = sc.nextInt();
        sc.nextLine(); // Limpeza de buffer
        System.out.print("Novo nome: ");
        String novoNome = sc.nextLine();
        System.out.print("Novo email: ");
        String novoEmail = sc.nextLine();
        gerenciador.atualizarVendedor(id, novoNome, novoEmail);
    }

    /**
     * Solicita o ID de um vendedor para excluí-lo.
     * @param sc Objeto Scanner para ler a entrada do usuário.
     * @param gerenciador Objeto GerenciadorVendas para acessar a lógica de banco de dados.
     */
    private static void excluirVendedor(Scanner sc, GerenciadorVendas gerenciador) {
        System.out.println("\n--- Excluir Vendedor ---");
        try {
            System.out.print("Digite o ID do vendedor a ser excluído: ");
            int id = sc.nextInt();
            gerenciador.excluirVendedor(id);
        } catch (DbException e) {
            System.out.println("Erro ao deletar: " + e.getMessage());
        }
    }

    /**
     * Solicita os dados de uma nova venda para registrá-la.
     * @param sc Objeto Scanner para ler a entrada do usuário.
     * @param gerenciador Objeto GerenciadorVendas para acessar a lógica de banco de dados.
     */
    private static void registrarVenda(Scanner sc, GerenciadorVendas gerenciador) {
        System.out.println("\n--- Registrar Nova Venda ---");
        try {
            System.out.print("ID do vendedor: ");
            int id = sc.nextInt();
            System.out.print("Valor da venda: ");
            double valor = sc.nextDouble();
            gerenciador.registrarVenda(id, valor);
        } catch (DbException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    /**
     * Solicita os dados de uma nova meta para defini-la.
     * @param sc Objeto Scanner para ler a entrada do usuário.
     * @param gerenciador Objeto GerenciadorVendas para acessar a lógica de banco de dados.
     */
    private static void definirMeta(Scanner sc, GerenciadorVendas gerenciador) {
        System.out.println("\n--- Definir Nova Meta ---");
        try {
            System.out.print("ID do vendedor: ");
            int vendedorId = sc.nextInt();
            System.out.print("Mês da meta (1-12): ");
            int mes = sc.nextInt();
            System.out.print("Ano da meta: ");
            int ano = sc.nextInt();
            System.out.print("Valor da meta: ");
            double valorMeta = sc.nextDouble();
            gerenciador.definirMeta(vendedorId, mes, ano, valorMeta);
        } catch (DbException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    /**
     * Solicita os dados para gerar um relatório de desempenho de um vendedor.
     * @param sc Objeto Scanner para ler a entrada do usuário.
     * @param gerenciador Objeto GerenciadorVendas para acessar a lógica de banco de dados.
     */
    private static void gerarRelatorioVendedor(Scanner sc, GerenciadorVendas gerenciador) {
        System.out.println("\n--- Gerar Relatório ---");
        try {
            System.out.print("ID do vendedor: ");
            int id = sc.nextInt();
            System.out.print("Mês (1-12): ");
            int mes = sc.nextInt();
            System.out.print("Ano: ");
            int ano = sc.nextInt();
            gerenciador.gerarRelatorioVendedor(id, mes, ano);
        } catch (DbException e) {
            System.out.print("Erro de banco de dados: " + e.getMessage());
        }
        sc.nextLine();
    }
}