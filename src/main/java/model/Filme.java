package model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;

import java.time.Duration;

@Entity
public class Filme extends PanacheEntityBase {

    @Id
    public long idTmdb;

    @Lob
    public String titulo;

    public String sinopse;
    public Duration duracao;

}
