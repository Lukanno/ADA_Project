package dto;

import model.Sala;
import enums.TipoAudio;
import enums.TipoVideo;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class SessaoResponseDTO {
    public Long id;
    public Long idFilme;
    public String nomeFilme;
    public Object duracao;//
    public LocalDateTime horario;
    public Sala sala;
    public TipoVideo tipoVideo;
    public TipoAudio tipoAudio;
    public BigDecimal precoInteira;


    // Construtor vazio para Jackson
    public SessaoResponseDTO() {}
}