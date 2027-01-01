package dao;


import model.*;

import java.util.*;

public class SegnalazioneDaoMem implements SegnalazioneDao{

    private final Map<String, Segnalazione> segnalazioni = new HashMap<>();

    public void salva(Segnalazione segnalazione){
        segnalazioni.put(segnalazione.getID(), segnalazione);
    }

    public Optional<Segnalazione> trovaPerID(String ID){
        return Optional.ofNullable(segnalazioni.get(ID));
    }

    public List<Segnalazione> trovaPerPaziente(String idPaziente){
        List<Segnalazione> lista_segnalazioni = new ArrayList<>();
        for(Segnalazione s: segnalazioni.values()){
            if(s.getPaziente().getID().equals(idPaziente)){
                lista_segnalazioni.add(s);
            }
        }
        return lista_segnalazioni;
    }
}
