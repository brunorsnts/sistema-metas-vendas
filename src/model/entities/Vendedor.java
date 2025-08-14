package model.entities;

import java.io.Serializable;
import java.util.Objects;

/**
 * Representa um Vendedor no sistema.
 * Contém informações básicas como ID, nome e email.
 */
public class Vendedor implements Serializable {

    // Número de versão padrão para a serialização.
    private static final long serialVersionUID = 1L;

    private Integer id;
    private String nome;
    private String email;

    /**
     * Construtor padrão.
     */
    public Vendedor() {
    }

    /**
     * Construtor com todos os campos.
     * @param id O identificador único do vendedor.
     * @param nome O nome completo do vendedor.
     * @param email O email do vendedor.
     */
    public Vendedor(Integer id, String nome, String email) {
        this.id = id;
        this.nome = nome;
        this.email = email;
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Compara dois objetos Vendedor com base no ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Vendedor vendedor = (Vendedor) o;
        return Objects.equals(id, vendedor.id);
    }

    /**
     * Gera um código hash para o objeto com base no ID.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    /**
     * Retorna uma representação em String do objeto Vendedor.
     */
    @Override
    public String toString() {
        return "Vendedor{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}