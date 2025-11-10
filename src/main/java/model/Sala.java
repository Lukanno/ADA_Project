package model; // Ajuste o pacote base, se necessário

import enums.TipoVideo;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import vo.Assento;

import java.util.Set;

@Entity
@Table(name = "sala") // Boa prática: especificar o nome da tabela
public class Sala extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Adicionado para geração automática
    public long id;

    // 1. Persistência de Enum como String (Mais seguro)
    @Enumerated(EnumType.STRING)
    public TipoVideo tipoTela;
    public int numeroFileiras;
    public int numeroColunas;


    public @NotNull(message = "A capacidade máxima é obrigatória.") @Min(value = 1, message = "A capacidade deve ser de pelo menos 1 assento.") int capacidadeMaxima;

    // O JPA exige o construtor padrão (sempre necessário)
    public Sala() {}

    // O restante dos getters e setters omitidos...

    public TipoVideo getTipoTela() {
        return tipoTela;
    }

    public void setTipoTela(TipoVideo tipoTela) {
        this.tipoTela = tipoTela;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getNumeroFileiras() {
        return numeroFileiras;
    }

    public void setNumeroFileiras(int numeroFileiras) {
        this.numeroFileiras = numeroFileiras;
    }

    public int getNumeroColunas() {
        return numeroColunas;
    }

    public void setNumeroColunas(int numeroColunas) {
        this.numeroColunas = numeroColunas;
    }
}