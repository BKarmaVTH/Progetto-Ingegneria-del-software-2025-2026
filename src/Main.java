

// Oggetto Optional è un contenitore che può essere non nullo o vuoto
// (Evita eventuali NullPointerException)
import java.time.LocalDate;
import java.util.Optional;
import dao.*;
import model.*;

public class Main{
    public static void main(String[] args){
        UtenteDao utentedao1 = new UtenteDaoMem();
        SegnalazioneDao segnalazionedao = new SegnalazioneDaoMem();
        RilevazioneGlicemiaDao rilevazioneglicemiadao = new RilevazioneGlicemiaDaoMem();

        Medico medico1 = new Medico("M01", "Iulian", "Braga", "Dio_bastardo89", "iulsfrocio@gmail.com");
        Paziente paziente1 = new Paziente("P01", "Mario", "Rossi", "Dio_negro89", medico1);
        utentedao1.salva(paziente1);

        Optional<Utente> trovato1 = utentedao1.trovaPerID("P01");
        if(trovato1.isPresent()){
            System.out.println("Trovato: "+ trovato1.get().getNomeCompleto());
        }

        Optional<Utente> trovato2 = utentedao1.trovaPerID("P02");
        if(trovato2.isPresent()){
            System.out.println("Trovato: "+ trovato2.get().getNomeCompleto());
        }else{
            System.out.println("Utente non trovato");
        }

        Segnalazione s1 = new Segnalazione(paziente1, TipoSegnalazione.SINTOMO, "Nausea", LocalDate.now(), null);
        RilevazioneGlicemia r1 = new RilevazioneGlicemia(paziente1, LocalDate.now(), "100mg/dl", MomentoPasto.DOPO_PASTO);
        segnalazionedao.salva(s1);
        rilevazioneglicemiadao.salva(r1);

        System.out.println("Segnalazioni di " + paziente1.getID() +": "+segnalazionedao.trovaPerPaziente(paziente1.getID()).size());
        System.out.println("Rilevazioni di " + paziente1.getID() + ": "+ rilevazioneglicemiadao.trovaPerPaziente(paziente1.getID()).size());


    }
}
