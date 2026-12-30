package model;

public class Paziente extends Utente{

    private Medico medicoRif;

    // Costruttore
    // Ho aggiunto medicoRif, non so se vada bene così
    public Paziente(String ID, String Nome, String Cognome, String Password, Medico medicoRif){
        super(ID, Nome, Cognome, Password);
        this.medicoRif = medicoRif;
    }


}