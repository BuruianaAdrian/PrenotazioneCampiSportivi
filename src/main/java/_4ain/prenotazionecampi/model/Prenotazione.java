package _4ain.prenotazionecampi.model;

public class Prenotazione {
    private String nomeUtente;
    private Campo campo;
    private int ora;

    public Prenotazione(String nomeUtente, Campo campo, int ora) {
        this.nomeUtente = nomeUtente;
        this.campo = campo;
        this.ora = ora;
    }

    public String getNomeUtente() {
        return nomeUtente;
    }

    public Campo getCampo() {
        return campo;
    }

    public int getOra() {
        return ora;
    }
}
