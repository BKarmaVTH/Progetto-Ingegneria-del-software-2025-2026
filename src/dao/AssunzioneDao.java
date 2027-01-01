package dao;

import java.util.Optional;
import model.*;

public interface AssunzioneDao {

    void salva(Assunzione assunzione);

    Optional<Assunzione> trovaPerID(String ID);
}
