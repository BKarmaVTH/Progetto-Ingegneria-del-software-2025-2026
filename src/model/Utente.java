package model;


public abstract class Utente {

    private final String ID;
    private String nome;
    private String cognome;
    private String password;

    // Costruttore
    protected Utente(String ID,String nome, String cognome, String password){
        this.ID = ID;
        this.nome = nome;
        this.cognome = cognome;
        this.password = password;
    }

    // Metodi getter
    public String getNome(){
        return this.nome;
    }
    public String getCognome(){
        return this.cognome;
    }
    public String getID(){
        return this.ID;
    }
    public String getNomeCompleto(){
        return getNome() + " " + getCognome();
    }

    // Metodo da implementare su "service"
    public int login(String ID, String password){
        return 0;
    }

    // Verifica che password sia corretta
    public boolean isPassword(String insert_pass){

        if(insert_pass.equals(this.password)){
            return true;
        }
        return false;
    }
}

