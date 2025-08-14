package db;

/**
 * Exceção personalizada para erros relacionados ao banco de dados.
 * <p>
 * Por herdar de {@link RuntimeException}, esta é uma exceção "não checada",
 * o que significa que não somos obrigados a tratá-la com try-catch em todos os
 * métodos, deixando o código da camada de serviço/dados mais limpo.
 * A exceção será tratada apenas na camada principal do programa (UI).
 */
public class DbException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    /**
     * Constrói uma nova DbException com a mensagem de erro especificada.
     * @param msg A mensagem de detalhe do erro.
     */
    public DbException(String msg) {
        super(msg);
    }
}