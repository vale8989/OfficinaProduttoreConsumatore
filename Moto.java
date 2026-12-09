public class Moto {
    private String targa;
    private String modello;
    private Cliente proprietario;

    public Moto(String targa, String modello, Cliente proprietario) {
        this.targa = targa;
        this.modello = modello;
        this.proprietario = proprietario;
    }

    public String getTarga() {
        return targa;
    }

    public String getModello() {
        return modello;
    }

    public Cliente getProprietario() {
        return proprietario;
    }

    @Override
    public String toString() {
        return modello + " (" + targa + ") di " + proprietario.getNome();
    }
}
