package de.heuer.taskdatabase.task;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
public class Task {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private String projekt;

    @Column(nullable = false, updatable = false)
    private String kennung;

    private String titel;

    @Column(nullable = false)
    private String beschreibung;

    @Column(nullable = false)
    private short prioritaet = 2;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status = Status.GEMELDET;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private Instant erstelltAm;


    protected Task(){
    }


    public Task(String projekt, String kennung, String beschreibung){
        this.projekt = projekt;
        this.kennung = kennung;
        this.beschreibung = beschreibung;
    }


    public Long getId() {
        return id;
    }

    public String getTitel() {
        return titel;
    }

    public void setTitel(String titel) {
        this.titel = titel;
    }

    public String getProjekt() {
        return projekt;
    }

    public String getKennung() {
        return kennung;
    }

    public String getBeschreibung() {
        return beschreibung;
    }

    public void setBeschreibung(String beschreibung) {
        this.beschreibung = beschreibung;
    }

    public short getPrioritaet() {
        return prioritaet;
    }

    public void setPrioritaet(short prioritaet) {
        this.prioritaet = prioritaet;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Instant getErstelltAm() {
        return erstelltAm;
    }


    @Override
    public String toString(){
        return "Task{" +
                "id=" + id +
                ", projekt='" + projekt + '\'' +
                ", kennung='" + kennung + '\'' +
                ", titel='" + titel + '\'' +
                ", beschreibung='" + beschreibung + '\'' +
                ", prioritaet=" + prioritaet +
                ", status=" + status +
                ", erstelltAm=" + erstelltAm +
                '}';
    }
}
