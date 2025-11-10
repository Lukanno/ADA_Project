package enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum TipoIngresso {
    INTEIRA,
    MEIA; // <--- ADICIONE ESTE PONTO E VÍRGULA AQUI!

    @JsonCreator
    public static TipoIngresso fromValue(String value) { // <-- CORREÇÃO: Removido 'Enum<TipoIngresso>'
        // Tenta encontrar a constante, ignorando caixa (toLowerCase) para ser mais flexível
        for (TipoIngresso tipo : TipoIngresso.values()) {
            if (tipo.name().equalsIgnoreCase(value)) {
                return tipo;
            }
        }
        // Se a string não for encontrada, lança a exceção (resultando no 400 Bad Request)
        throw new IllegalArgumentException("Valor de TipoIngresso inválido: " + value);
    }

    // Opcional: Garante que a serialização de volta para o JSON use o nome da constante
    @JsonValue
    public String toValue() {
        return this.name();
    }
}
