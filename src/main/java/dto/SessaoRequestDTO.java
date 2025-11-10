package dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SessaoRequestDTO {

    @NotNull(message = "O ID do Filme é obrigatório.")
    @Min(value = 1, message = "O ID do Filme deve ser positivo.")
    public Long idFilme;

    public String nomeFilme;

    @NotNull(message = "O ID da Sala é obrigatório.")
    @Min(value = 1, message = "O ID da Sala deve ser positivo.")
    public Long idSala;

    @NotNull(message = "O horário de início é obrigatório.")
    @FutureOrPresent(message = "O horário de início deve ser no presente ou futuro.")
    public LocalDateTime horarioInicio;

    @NotNull(message = "O preço é obrigatório.")
    @Min(value = 1, message = "O preço deve ser maior que zero.")
    public BigDecimal precoInteira;

    @NotNull(message = "O Tipo de Áudio é obrigatório.")
    @Pattern(regexp = "DUBLADO|ORIGINAL|IMAX", message = "Tipo de áudio inválido.")
    public String tipoAudio;

    @NotNull(message = "O Tipo de Vídeo é obrigatório.")
    @Pattern(regexp = "VIDEO_2D|VIDEO_3D", message = "Tipo de vídeo inválido.")
    public String tipoVideo;
}