package model.entities;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

/**
 * Representa uma única transação de venda realizada por um Vendedor.
 */
public class Venda implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private Date dataVenda;
    private Double valorVenda;

    // Associa esta venda a um Vendedor específico.
    private Vendedor vendedor;

    public Venda() {
    }

    public Venda(Integer id, Date dataVenda, Double valorVenda, Vendedor vendedor) {
        this.id = id;
        this.dataVenda = dataVenda;
        this.valorVenda = valorVenda;
        this.vendedor = vendedor;
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(Date dataVenda) {
        this.dataVenda = dataVenda;
    }



    public Double getValorVenda() {
        return valorVenda;
    }

    public void setValorVenda(Double valorVenda) {
        this.valorVenda = valorVenda;
    }

    public Vendedor getVendedor() {
        return vendedor;
    }

    public void setVendedor(Vendedor vendedor) {
        this.vendedor = vendedor;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Venda venda = (Venda) o;
        return Objects.equals(id, venda.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Venda{" +
                "id=" + id +
                ", dataVenda=" + dataVenda +
                ", valorVenda=" + valorVenda +
                ", vendedor=" + vendedor.getNome() + // Mostra apenas o nome
                '}';
    }
}