package model;

import enums.TipoAudio;
import enums.TipoVideo;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Sessao extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public long id;

    // 1. CHAVE DE LIGAÇÃO COM A API EXTERNA (Integração)
    public Long idFilme;

    public LocalDateTime horario;

    @ManyToOne
    @JoinColumn(name = "sala_id")
    public Sala sala;

    // 3. ENUMERAÇÕES COM PERSISTÊNCIA STRING
    @Enumerated(EnumType.STRING)
    public TipoVideo tipoVideo;

    @Enumerated(EnumType.STRING)
    public TipoAudio tipoAudio;

    public
    BigDecimal precoInteira;


    public Sessao() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Long getIdFilme() {
        return idFilme;
    }

    public void setIdFilme(Long idFilme) {
        this.idFilme = idFilme;
    }

    public LocalDateTime getHorario() {
        return horario;
    }

    public void setHorario(LocalDateTime horario) {
        this.horario = horario;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public TipoVideo getTipoVideo() {
        return tipoVideo;
    }

    public void setTipoVideo(TipoVideo tipoVideo) {
        this.tipoVideo = tipoVideo;
    }

    public TipoAudio getTipoAudio() {
        return tipoAudio;
    }

    public void setTipoAudio(TipoAudio tipoAudio) {
        this.tipoAudio = tipoAudio;
    }

    public BigDecimal getPrecoInteira() {
        return precoInteira;
    }

    public void setPrecoInteira(BigDecimal precoInteira) {
        this.precoInteira = precoInteira;
    }
}