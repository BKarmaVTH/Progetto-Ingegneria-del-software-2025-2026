package dao;

import java.util.List;
import java.util.Optional;
import model.*;

public interface SegnalazioneDao {

    void salva(Segnalazione segnalazione);

    Optional<Segnalazione> trovaPerID(String ID);

    List<Segnalazione> trovaPerPaziente(String idPaziente);
}
