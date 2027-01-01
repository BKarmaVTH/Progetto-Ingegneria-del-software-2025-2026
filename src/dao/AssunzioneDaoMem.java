package dao;

import model.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AssunzioneDaoMem implements AssunzioneDao{

    private final Map<String, Assunzione> assunzioni = new HashMap<>();

    public void salva(Assunzione assunzione){
        assunzioni.put(assunzione.getID(), assunzione);
    }

    public Optional<Assunzione> trovaPerID(String ID){
        return Optional.ofNullable(assunzioni.get(ID));
    }
}
