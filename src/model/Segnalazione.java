package model;

// Libreria per le date
import java.time.LocalDate;
// Libreria per generazione ID casuale
import java.util.UUID;

public class Segnalazione {
    private final String ID;
    private final Paziente paziente;
    private final TipoSegnalazione tipo;
    private String descrizione;
    private final LocalDate inizio;
    // Fine può essere null perché un sintomo può iniziare e non finire, come per le patologie o terapie
    private LocalDate fine;

    // Costruttore per nuova segnalazione
    public Segnalazione(Paziente paziente, TipoSegnalazione tipo, String descrizione, LocalDate inizio, LocalDate fine){
        this(UUID.randomUUID().toString(), paziente, tipo, descrizione, inizio, fine);

    }

    // Costruttore per database
    public Segnalazione(String ID, Paziente paziente, TipoSegnalazione tipo, String descrizione, LocalDate inizio, LocalDate fine){
        // Controlli degli inserimenti nei campi
        if(ID == null || ID.isBlank()){
            throw new IllegalArgumentException("[ERRORE]: ID mancante");
        }
        if(paziente == null){
            throw new IllegalArgumentException("[ERRORE]: Paziente non specificato");
        }
        if(inizio == null){
            throw new IllegalArgumentException("[ERRORE]: Data inizio della segnalazione mancante");
        }
        if(tipo == null){
            throw new IllegalArgumentException("[ERRORE]: Tipo di segnalazione mancante");
        }
        if(descrizione == null || descrizione.isBlank()){
            throw new IllegalArgumentException("[ERRORE]: Descrizione della segnalazione mancante");
        }

        // Verifica che la fine non sia precedente all'inizio
        if(fine != null && fine.isBefore(inizio)){
            throw new IllegalArgumentException("[ERRORE]: La fine non può precedere l'inizio");
        }
        this.ID = ID;
        this.paziente = paziente;
        this.tipo = tipo;
        this.descrizione = descrizione;
        this.inizio = inizio;
        this.fine = fine;

    }

    // Getter
    public String getID(){
        return this.ID;
    }

    public Paziente getPaziente(){
        return this.paziente;
    }

    public TipoSegnalazione getTipo(){
        return this.tipo;
    }

    public String getDescrizione(){
        return this.descrizione;
    }

    public LocalDate getInizio(){
        return this.inizio;
    }

    public LocalDate getFine(){
        return this.fine;
    }


    // Forse da mettere su package ui
    public String getPeriodoAssociato(){
        if(this.fine == null){
            return "Inizio: "+ this.inizio;
        }
        return "Inizio: "+this.inizio + " - Fine: "+ this.fine;
    }

    // Setter
    // Se segnalazione termina, possibilità di aggiungere il periodo di fine
    // (DA RIVEDERE)
    public void setFine(LocalDate termine){
        if(this.fine != null){
            throw new IllegalStateException("[ERRORE]: La segnalazione è già terminata");
        }
        if(this.fine == null && termine.isBefore(this.inizio)){
            throw new IllegalArgumentException("[ERRORE]: La data di fine della segnalazione non può precedere l'inizio");
        }
        this.fine = termine;
    }

}
