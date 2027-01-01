package model;

import java.time.LocalDate;
import java.util.UUID;

public class RilevazioneGlicemia extends Registrazione{

    private String valore;
    private final MomentoPasto momento;

    // Nuova rilevazione che genera l'ID e richiama il secondo costruttore con this
    public RilevazioneGlicemia(Paziente paziente, LocalDate dataOra, String valore, MomentoPasto momento){
        this(UUID.randomUUID().toString(), paziente, dataOra, valore, momento);
    }

    // Rilevazione per database
    public RilevazioneGlicemia(String ID, Paziente paziente, LocalDate dataOra, String valore, MomentoPasto momento){
        super(ID, paziente, dataOra);

        // Mancano tutte le verifiche del completamento campi (vedi Classe Segnalazione)
        this.valore = valore;
        this.momento = momento;
    }

    // Getter
    public String getValore(){
        return this.valore;
    }

    public MomentoPasto getMomento(){
        return this.momento;
    }
}
