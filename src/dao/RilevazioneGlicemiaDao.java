package dao;

import model.RilevazioneGlicemia;

import java.util.List;
import java.util.Optional;

public interface RilevazioneGlicemiaDao {
    void salva(RilevazioneGlicemia rilevazioneglic);
    Optional<RilevazioneGlicemia> trovaPerID(String ID);
    List<RilevazioneGlicemia> trovaPerPaziente(String idPaziente);
}
