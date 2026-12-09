import java.util.ArrayList;
import java.util.List;

public class GestoreMagazzino {
    private List<Moto> storicoMoto = new ArrayList<>();
    private Moto motoCorrente;
    public boolean libero = true; // true = magazzino vuoto, può accettare una moto

    // Metodo richiamato dal Thread Meccanico (Consumatore)
    public synchronized Moto riparaMoto(String infoMeccanico) throws InterruptedException {
        while (libero) {
            System.out.println("Nessuna moto in magazzino per " + infoMeccanico);
            wait(); // Il meccanico si mette in attesa finché non arriva una moto
        }

        Moto motoDaRiparare = this.motoCorrente;
        System.out.println("Inizio riparazione: " + motoDaRiparare + " da parte di " + infoMeccanico);
        
        // Simulazione del tempo necessario per la riparazione
        Thread.sleep(1000);

        System.out.println("Riparata: " + motoDaRiparare + " da " + infoMeccanico);
        storicoMoto.add(motoDaRiparare); // Salva la moto nello storico
        this.motoCorrente = null;
        this.libero = true; // Il magazzino torna libero

        notifyAll(); // Risveglia i clienti in attesa di consegnare
        return motoDaRiparare;
    }

    // Metodo richiamato dal Thread Cliente (Produttore)
    public synchronized void addMoto(Moto nuovaMoto) throws InterruptedException {
        String nomeCliente = nuovaMoto.getProprietario().getNome();
        while (!libero) {
            System.out.println(nomeCliente + " deve attendere: magazzino occupato da un'altra moto");
            wait(); // Aspetta che la moto precedente venga riparata
        }

        this.motoCorrente = nuovaMoto;
        System.out.println("Consegnata in magazzino: " + motoCorrente + " da " + nomeCliente);
        this.libero = false; // Il magazzino ora è occupato

        notifyAll(); // Risveglia il meccanico
    }

    public synchronized List<Moto> getStoricoMoto() {
        return storicoMoto;
    }
}
