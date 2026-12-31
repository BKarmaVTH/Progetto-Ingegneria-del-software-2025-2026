package model;

public class Medico extends Utente{

    private String email;

    // Costruttore
    public Medico(String ID, String nome, String cognome, String password, String email){
        super(ID, nome, cognome, password);
        this.email = email;
    }

    // Email getter (Esclusivo per il medico), da capire per il paziente quando deve scrivere al medico
    public String getEmail(){
        return this.email;
    }
}