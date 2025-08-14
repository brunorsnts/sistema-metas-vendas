package db;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.*;
import java.util.Properties;

/**
 * Classe central que gerencia todas as operações de banco de dados
 * para o sistema de metas de vendas.
 *
 * @author brunorsnts (ou seu nome/usuário)
 * @version 1.0
 * @since 2025-08-14
 */
public class GerenciadorVendas {

    /**
     * Carrega as propriedades de conexão do arquivo db.properties.
     * @return Um objeto Properties com a URL, usuário e senha do banco.
     * @throws DbException se o arquivo db.properties não for encontrado.
     */
    private static Properties loadProperties() {
        try (FileInputStream fs = new FileInputStream("db.properties")) {
            Properties props = new Properties();
            props.load(fs);
            return props;
        } catch (IOException e) {
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Estabelece e retorna uma conexão com o banco de dados H2.
     * @return Um objeto Connection pronto para ser usado.
     * @throws DbException se a conexão falhar.
     */
    private static Connection getConnection() {
        try {
            Properties props = loadProperties();
            String url = props.getProperty("dburl");
            return DriverManager.getConnection(url, props);
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Insere um novo vendedor na tabela 'vendedores'.
     * @param nome O nome completo do vendedor.
     * @param email O email do vendedor, que deve ser único.
     */
    public void adicionarVendedor(String nome, String email) {
        // O try-with-resources garante que a conexão e o statement serão fechados automaticamente.
        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(
                     "INSERT INTO vendedores (nome, email) VALUES (?, ?)",
                     Statement.RETURN_GENERATED_KEYS // Pede ao banco para retornar o novo ID criado
             )) {

            st.setString(1, nome);
            st.setString(2, email);

            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0) {
                try (ResultSet rs = st.getGeneratedKeys()) {
                    if (rs.next()) {
                        int newId = rs.getInt(1);
                        System.out.println("Vendedor adicionado com sucesso! ID = " + newId);
                    }
                }
            } else {
                System.out.println("Nenhuma linha foi adicionada. A inserção falhou.");
            }
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Atualiza os dados de um vendedor existente com base no seu ID.
     * @param id O ID do vendedor a ser atualizado.
     * @param novoNome O novo nome para o vendedor.
     * @param novoEmail O novo email para o vendedor.
     */
    public void atualizarVendedor(int id, String novoNome, String novoEmail) {
        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(
                     "UPDATE vendedores SET nome = ?, email = ? WHERE id = ?"
             )) {

            st.setString(1, novoNome);
            st.setString(2, novoEmail);
            st.setInt(3, id);

            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Vendedor atualizado com sucesso!");
            } else {
                System.out.println("Nenhum vendedor encontrado com o ID fornecido. Nenhuma atualização foi feita.");
            }
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Exclui um vendedor do banco de dados com base no seu ID.
     * @param id O ID do vendedor a ser excluído.
     * @throws DbException se o vendedor tiver vendas ou metas associadas, impedindo a exclusão.
     */
    public void excluirVendedor(int id) {
        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(
                     "DELETE FROM vendedores WHERE id = ?"
             )) {

            st.setInt(1, id);
            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Vendedor excluído com sucesso!");
            } else {
                System.out.println("Nenhum vendedor encontrado com o ID fornecido. Nenhuma exclusão foi feita.");
            }
        } catch (SQLException e) {
            // Código de erro padrão para violação de chave estrangeira (foreign key violation)
            if (e.getErrorCode() == 23503) {
                throw new DbException("Não é possível excluir o vendedor, pois ele possui vendas ou metas associadas.");
            }
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Registra uma nova venda para um vendedor na data atual.
     * @param vendedorId O ID do vendedor que realizou a venda.
     * @param valor O valor monetário da venda.
     */
    public void registrarVenda(int vendedorId, double valor) {
        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(
                     "INSERT INTO vendas (data_venda, valor_venda, vendedor_id) VALUES (?, ?, ?)"
             )) {

            // Pega a data atual para registrar a venda.
            java.util.Date dataAtual = new java.util.Date();
            java.sql.Date dataSql = new java.sql.Date(dataAtual.getTime());

            st.setDate(1, dataSql);
            st.setDouble(2, valor);
            st.setInt(3, vendedorId);

            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Venda de R$ " + String.format("%.2f", valor) + " registrada com sucesso!");
            } else {
                System.out.println("Falha ao registrar a venda.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 23503) {
                throw new DbException("Não foi possível registrar a venda. O vendedor com o ID fornecido não existe.");
            }
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Define uma meta de vendas para um vendedor em um mês/ano específico.
     * @param vendedorId O ID do vendedor.
     * @param mes O mês da meta (1-12).
     * @param ano O ano da meta.
     * @param valorMeta O valor monetário da meta.
     */
    public void definirMeta(int vendedorId, int mes, int ano, double valorMeta) {
        try (Connection conn = getConnection();
             PreparedStatement st = conn.prepareStatement(
                     "INSERT INTO metas (mes, ano, valor_meta, vendedor_id) VALUES (?, ?, ?, ?)"
             )) {

            st.setInt(1, mes);
            st.setInt(2, ano);
            st.setDouble(3, valorMeta);
            st.setInt(4, vendedorId);

            int rowsAffected = st.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Meta de R$ " + String.format("%.2f", valorMeta) + " para o mês " + mes + "/" + ano + " definida com sucesso!");
            } else {
                System.out.println("Falha ao definir a meta.");
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 23503) {
                throw new DbException("Não foi possível definir a meta. O vendedor com o ID fornecido não existe.");
            }
            throw new DbException(e.getMessage());
        }
    }

    /**
     * Busca dados das três tabelas, calcula e imprime um relatório de desempenho
     * para um vendedor em um determinado mês e ano.
     * @param vendedorId O ID do vendedor a ser consultado.
     * @param mes O mês do relatório.
     * @param ano O ano do relatório.
     */
    public void gerarRelatorioVendedor(int vendedorId, int mes, int ano) {
        try (Connection conn = getConnection()) {
            String nomeVendedor = "";
            double valorMeta = 0.0;
            double totalVendido = 0.0;
            int numeroDeVendas = 0;

            // --- 1. Buscar o nome do vendedor ---
            try (PreparedStatement st = conn.prepareStatement("SELECT nome FROM vendedores WHERE id = ?")) {
                st.setInt(1, vendedorId);
                try (ResultSet rs = st.executeQuery()) {
                    if (rs.next()) {
                        nomeVendedor = rs.getString("nome");
                    } else {
                        System.out.println("Erro: Vendedor com ID " + vendedorId + " não encontrado.");
                        return; // Encerra o método se o vendedor não existe.
                    }
                }
            }

            // --- 2. Buscar a meta do vendedor para o período ---
            try (PreparedStatement st = conn.prepareStatement("SELECT valor_meta FROM metas WHERE vendedor_id = ? AND mes = ? AND ano = ?")) {
                st.setInt(1, vendedorId);
                st.setInt(2, mes);
                st.setInt(3, ano);
                try (ResultSet rs = st.executeQuery()) {
                    if (rs.next()) {
                        valorMeta = rs.getDouble("valor_meta");
                    } else {
                        System.out.println("Aviso: Nenhuma meta definida para este vendedor no período " + mes + "/" + ano + ".");
                    }
                }
            }

            // --- 3. Buscar o total vendido e o número de vendas no período ---
            // EXTRACT é uma função SQL padrão para extrair partes de uma data.
            try (PreparedStatement st = conn.prepareStatement(
                    "SELECT SUM(valor_venda), COUNT(*) FROM vendas WHERE vendedor_id = ? AND EXTRACT(MONTH FROM data_venda) = ? AND EXTRACT(YEAR FROM data_venda) = ?")) {
                st.setInt(1, vendedorId);
                st.setInt(2, mes);
                st.setInt(3, ano);
                try (ResultSet rs = st.executeQuery()) {
                    if (rs.next()) {
                        totalVendido = rs.getDouble(1); // O primeiro resultado é a SOMA (SUM)
                        numeroDeVendas = rs.getInt(2);   // O segundo resultado é a CONTAGEM (COUNT)
                    }
                }
            }

            // --- 4. Calcular e Imprimir o Relatório ---
            double faltaParaMeta = Math.max(0, valorMeta - totalVendido); // Math.max para não mostrar valor negativo

            System.out.println("\n--- RELATÓRIO DE DESEMPENHO ---");
            System.out.println("Vendedor: " + nomeVendedor + " (ID: " + vendedorId + ")");
            System.out.println("Período: " + String.format("%02d", mes) + "/" + ano);
            System.out.println("----------------------------------");
            System.out.println("Meta do mês: R$ " + String.format("%.2f", valorMeta));
            System.out.println("Total vendido: R$ " + String.format("%.2f", totalVendido));
            System.out.println("Número de vendas realizadas: " + numeroDeVendas);
            System.out.println("----------------------------------");

            if (totalVendido >= valorMeta && valorMeta > 0) {
                System.out.println("🎉 Parabéns! A meta foi atingida e superada!");
            } else {
                System.out.println("Falta para bater a meta: R$ " + String.format("%.2f", faltaParaMeta));
            }
            System.out.println("----------------------------------");

        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
    }
}