package model;

import java.time.LocalDate;
import java.util.UUID;

public abstract class Registrazione {
    private final String ID;
    private final Paziente paziente;
    private final LocalDate dataOra;

    protected Registrazione(String ID, Paziente paziente, LocalDate dataOra){
        this.ID = ID;
        this.paziente = paziente;
        this.dataOra = dataOra;
    }

    // Getter
    public String getID(){
        return this.ID;
    }

    public Paziente getPaziente(){
        return this.paziente;
    }

    public LocalDate getDataOra(){
        return this.dataOra;
    }




}
