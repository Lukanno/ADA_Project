package dto;

import jakarta.validation.constraints.*;
import java.util.Set;
import vo.Assento; // Seu Value Object

public class SalaRequestDTO {

    @NotBlank(message = "O nome da sala é obrigatório.")
    @Size(max = 50, message = "O nome deve ter no máximo 50 caracteres.")
    public String nome;

    @NotNull(message = "A capacidade máxima é obrigatória.")
    @Min(value = 1, message = "A capacidade deve ser de pelo menos 1 assento.")
    public int capacidadeMaxima;

    @NotBlank(message = "O tipo de tela é obrigatório.")
    public String tipoTela; // Ex: 2D, 3D, IMAX, etc.

    @NotNull(message = "O número de fileiras é obrigatório.")
    @Min(value = 1, message = "O número de fileiras deve ser maior que zero.")
    public int numeroFileiras;

    @NotNull(message = "O número de colunas é obrigatório.")
    @Min(value = 1, message = "O número de colunas deve ser maior que zero.")
    public int numeroColunas;

    // Opcional: Para receber os assentos preferenciais na criação
    public Set<Assento> assentosPreferenciais;
    public long id;
}