package model;

import java.time.LocalDate;
import java.util.UUID;

public class Assunzione extends Registrazione{

    private final TipoAssunzione tipo;
    private final MomentoPasto momento;
    private String farmaco;
    private String quantita;

    public Assunzione(Paziente paziente, LocalDate dataOra, TipoAssunzione tipo, MomentoPasto momento, String farmaco, String quantita){
        this(UUID.randomUUID().toString(), paziente, dataOra, tipo, momento, farmaco, quantita);
    }

    public Assunzione(String ID, Paziente paziente, LocalDate dataOra, TipoAssunzione tipo, MomentoPasto momento, String farmaco, String quantita){
        super(ID, paziente, dataOra);

        // Mancano tutte le verifiche del completamento campi (vedi Classe Segnalazione)
        this.tipo = tipo;
        this.momento = momento;
        this.farmaco = farmaco;
        this.quantita = quantita;
    }

    public String getFarmaco(){
        return this.farmaco;
    }
    public String getQuantita(){
        return this.quantita;
    }
}
