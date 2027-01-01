package dao;

import model.RilevazioneGlicemia;

import java.util.*;

public class RilevazioneGlicemiaDaoMem implements RilevazioneGlicemiaDao{

    private final Map<String, RilevazioneGlicemia> rilevazioni = new HashMap<>();

    public void salva(RilevazioneGlicemia rilevazione){
        rilevazioni.put(rilevazione.getID(), rilevazione);
    }

    public Optional<RilevazioneGlicemia> trovaPerID(String ID){
        return Optional.ofNullable(rilevazioni.get(ID));
    }

    public List<RilevazioneGlicemia>  trovaPerPaziente(String idPaziente){
        List<RilevazioneGlicemia> lista_rilevazioni = new ArrayList<>();
        for(RilevazioneGlicemia r: rilevazioni.values()){
            if(r.getPaziente().getID().equals(idPaziente)){
                lista_rilevazioni.add(r);
            }
        }
        return lista_rilevazioni;
    }
}
