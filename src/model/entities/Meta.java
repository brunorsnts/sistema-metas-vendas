package model.entities;

import java.io.Serializable;
import java.util.Objects;

/**
 * Representa uma meta de vendas mensal para um Vendedor.
 */
public class Meta implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private Integer mes;
    private Integer ano;
    private Double valorMeta;

    // Associa esta meta a um Vendedor específico.
    private Vendedor vendedor;

    public Meta() {
    }

    public Meta(Integer id, Integer mes, Integer ano, Double valorMeta, Vendedor vendedor) {
        this.id = id;
        this.mes = mes;
        this.ano = ano;
        this.valorMeta = valorMeta;
        this.vendedor = vendedor;
    }

    // Getters e Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Double getValorMeta() {
        return valorMeta;
    }

    public void setValorMeta(Double valorMeta) {
        this.valorMeta = valorMeta;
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
        Meta meta = (Meta) o;
        return Objects.equals(id, meta.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Meta{" +
                "id=" + id +
                ", mes=" + mes +
                ", ano=" + ano +
                ", valorMeta=" + valorMeta +
                ", vendedor=" + vendedor.getNome() + // Mostra apenas o nome para ser mais limpo
                '}';
    }
}