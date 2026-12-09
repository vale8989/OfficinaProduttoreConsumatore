public class Main {
    public static void main(String[] args) throws InterruptedException {
        GestoreMagazzino magazzino = new GestoreMagazzino();

        // Un solo meccanico in erba (può riparare una moto alla volta)
        Meccanico meccanico = new Meccanico("12345678901", "Via Roma 15", magazzino);

        // Vari clienti con le proprie moto
        Cliente cliente1 = new Cliente("C1 - Mario", magazzino);
        cliente1.aggiungiMoto("AA111AA", "Ducati Monster");
        cliente1.aggiungiMoto("BB222BB", "Yamaha MT-07");

        Cliente cliente2 = new Cliente("C2 - Luca", magazzino);
        cliente2.aggiungiMoto("CC333CC", "Honda CBR");

        Cliente cliente3 = new Cliente("C3 - Sara", magazzino);
        cliente3.aggiungiMoto("DD444DD", "Kawasaki Z900");

        meccanico.start();
        cliente1.start();
        cliente2.start();
        cliente3.start();

        // Aspetta che tutti i clienti abbiano consegnato le loro moto
        cliente1.join();
        cliente2.join();
        cliente3.join();

        // Aspetta che l'ultima moto venga riparata e chiude il thread del meccanico
        Thread.sleep(1500);
        meccanico.interrupt();
        meccanico.join();

        // Stampa dello storico delle moto sistemate
        System.out.println("\n=== STORICO MOTO SISTEMATE ===");
        for (Moto m : magazzino.getStoricoMoto()) {
            System.out.println("- " + m);
        }
    }
}
