public class Meccanico extends Thread {
    private GestoreMagazzino magazzino;
    private String pIva;
    private String indirizzo;

    public Meccanico(String pIva, String indirizzo, GestoreMagazzino magazzino) {
        this.pIva = pIva;
        this.indirizzo = indirizzo;
        this.magazzino = magazzino;
    }

    @Override
    public void run() {
        try {
            // Il meccanico continua a lavorare finché non viene interrotto a fine programma
            while (!isInterrupted()) {
                Moto motoRiparata = magazzino.riparaMoto("Meccanico (P.IVA " + pIva + ")");
            }
        } catch (InterruptedException e) {
            System.out.println("Turno terminato per il meccanico di " + indirizzo);
        }
    }
}
