package dto;

import enums.TipoIngresso;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import vo.Assento;

public class IngressoRequestDTO {

    @NotNull(message = "O ID da Sessão é obrigatório.")
    @Min(value = 1, message = "ID de Sessão inválido.")
    public Long idSessao;

    @NotBlank(message = "O CPF do cliente é obrigatório.")
    public String cpfCliente; // Usaremos o CPF para buscar ou criar o Cliente

    @NotNull(message = "O tipo de ingresso é obrigatório.")
    public TipoIngresso tipoIngresso;

    // O Assento é um Value Object
    @NotNull(message = "O assento é obrigatório.")
    public Assento assento;
}