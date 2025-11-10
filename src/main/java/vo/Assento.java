package vo;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable // Anotação crucial para ElementCollection
public class Assento {

    public int fileira;
    public int coluna;

    // O JPA exige um construtor sem argumentos
    public Assento() {}

    public Assento(int fileira, int coluna) {
        this.fileira = fileira;
        this.coluna = coluna;
    }

    @Override
    public boolean equals(Object o) {
        // Se a referência é a mesma, são iguais.
        if (this == o) return true;
        // Se o objeto for nulo ou de classe diferente, não são iguais.
        if (o == null || getClass() != o.getClass()) return false;

        // Faz o cast para Assento
        Assento assento = (Assento) o;

        // Compara os campos primários: fileira e coluna.
        return fileira == assento.fileira &&
                coluna == assento.coluna;

    }

    @Override
    public int hashCode() {
        // Usa a classe Objects do Java para gerar um hash combinado de fileira e coluna.
        return Objects.hash(fileira, coluna);
    }
}