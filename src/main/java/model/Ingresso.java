package model;

import enums.TipoIngresso;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import vo.Assento;

@Entity
public class Ingresso extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;

    @ManyToOne
    public Cliente cliente;

    @ManyToOne
    public Sessao sessao;
    public Assento assento;
    public TipoIngresso tipoIngresso;
    boolean foiUtilizado = false;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Sessao getSessao() {
        return sessao;
    }

    public void setSessao(Sessao sessao) {
        this.sessao = sessao;
    }

    public Assento getAssento() {
        return assento;
    }

    public void setAssento(Assento assento) {
        this.assento = assento;
    }

    public TipoIngresso getTipoIngresso() {
        return tipoIngresso;
    }

    public void setTipoIngresso(TipoIngresso tipoIngresso) {
        this.tipoIngresso = tipoIngresso;
    }

    public boolean isFoiUtilizado() {
        return foiUtilizado;
    }

    public void setFoiUtilizado(boolean foiUtilizado) {
        this.foiUtilizado = foiUtilizado;
    }
}
