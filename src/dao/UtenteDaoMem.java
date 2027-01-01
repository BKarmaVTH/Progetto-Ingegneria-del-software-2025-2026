package dao;
import model.Utente;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UtenteDaoMem implements UtenteDao{

    private final Map<String, Utente> utenti = new HashMap<>();

    @Override
    public void salva(Utente utente){
        utenti.put(utente.getID(), utente);
    }

    public Optional<Utente> trovaPerID(String ID){
        return Optional.ofNullable(utenti.get(ID));
    }
}
