import java.util.ArrayList;
import java.util.List;

public class Cliente extends Thread {
    private GestoreMagazzino magazzino;
    private String nome;
    private List<Moto> listaMoto;

    public Cliente(String nome, GestoreMagazzino magazzino) {
        this.nome = nome;
        this.magazzino = magazzino;
        this.listaMoto = new ArrayList<>();
    }

    public void aggiungiMoto(String targa, String modello) {
        listaMoto.add(new Moto(targa, modello, this));
    }

    public String getNome() {
        return nome;
    }

    @Override
    public void run() {
        try {
            for (Moto moto : listaMoto) {
                magazzino.addMoto(moto);
            }
        } catch (InterruptedException e) {
            System.err.println(e.getMessage());
        }
    }
}
