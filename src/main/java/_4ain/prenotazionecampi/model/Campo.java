package _4ain.prenotazionecampi.model;

public class Campo {
    private String nome;
    private TipoCampo tipo;
    private boolean occupato;

    public Campo(String nome, TipoCampo tipo, boolean occupato) {
        this.nome = nome;
        this.tipo = tipo;
        this.occupato = occupato;
    }

    public void setOccupato(boolean occupato) {
        this.occupato = occupato;
    }

    public String getNome() {
        return nome;
    }

    public TipoCampo getTipo() {
        return tipo;
    }

    public boolean isOccupato() {
        return occupato;
    }

    @Override
    public String toString() {
        return nome;
    }

}
