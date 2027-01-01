package dao;

import model.Utente;
import java.util.Optional;

public interface UtenteDao {
    void salva(Utente utente);
    Optional<Utente> trovaPerID(String ID);
}
