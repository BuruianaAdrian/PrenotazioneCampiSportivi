package _4ain.prenotazionecampi.controller;

import _4ain.prenotazionecampi.model.Campo;
import _4ain.prenotazionecampi.model.Prenotazione;
import _4ain.prenotazionecampi.model.TipoCampo;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;

public class Controller {
    @FXML
    public ComboBox<Campo> comboBox;
    @FXML
    public TextField nome;
    @FXML
    public TextField tipo;
    @FXML
    public TextField stato;
    @FXML
    public TextField nomeUtente;
    @FXML
    public TextField ora;
    @FXML
    public TextArea textArea;


    ArrayList<Campo> campi = new ArrayList<>();
    ArrayList<Prenotazione> prenotazioni = new ArrayList<>();
    int index = 0;

    public void initialize(){
        campi.add(new Campo( "Tennis1" , TipoCampo.TENNIS, false));
        campi.add(new Campo( "Basket2" , TipoCampo.BASKET, false));
        campi.add(new Campo( "Calcio3" , TipoCampo.CALCIO, false));
        campi.add(new Campo( "Tennis4" , TipoCampo.TENNIS, false));

        comboBox.getItems().addAll(campi);
        comboBox.setValue(campi.getFirst());
        prossimoCampo();


        ora.textProperty().addListener((obs, oldText, newText) -> {
            aggiornaStato();
        });

        comboBox.setOnAction(e -> {
            aggiornaStato();
        });

    }

    public void prossimoCampo(){
        if(index == 4){
            index = 0;
        }

        Campo corrente = campi.get(index);

        String nome1 = corrente.getNome();
        TipoCampo tipo1 = corrente.getTipo();
        Boolean stato1 = corrente.isOccupato();

        nome.setText(nome1);
        tipo.setText(String.valueOf(tipo1));
        if(stato1){
            stato.setText("Occupato");
        }else{
            stato.setText("Libero");
        }
        index++;
        aggiornaStato();

    }


    public void aggiornaStato(){
        Campo campo = comboBox.getValue();
        String testo = ora.getText();

        int ora1;
        try {
            ora1 = Integer.parseInt(ora.getText());
        } catch(Exception e){
            if(testo.isEmpty()){
                textArea.setText(" ");
            }else {
                textArea.setText("Errore, inserisci numero da 0 a 23");
            }
            return;
        }

        boolean occupato = false;

        for(Prenotazione p : prenotazioni){
            if(p.getCampo().equals(campo) && p.getOra() == ora1){
                occupato = true;
            }
        }

        if(occupato){
            stato.setText("Occupato");
        } else {
            stato.setText("Libero");
        }
    }

    public void prenotaCampo(){
        String nomeUtente1 = nomeUtente.getText();
        String NomeCampo1 = nome.getText();
        Campo campo1 = null;
        for(Campo c : campi){
            if(c.getNome().equals(NomeCampo1)){
                campo1 = c;
            }
        }

        int ora1 = 0;
        try{
             ora1 = Integer.parseInt(ora.getText());
        } catch (Exception e) {
            textArea.setText("Insersci un numero valido per l'ora ( 9 , 10 , 12 ...)");
        }

        for(Prenotazione p : prenotazioni){
            if(p.getCampo().equals(campo1) && p.getOra() == ora1){
                textArea.setText("Campo gia prenotato in quel ora.");
                return;
            }
        }

        prenotazioni.add(new Prenotazione(nomeUtente1, campo1, ora1));
        textArea.setText("Prenotazione effettuata");
        aggiornaStato();

    }

    public void showCampo(){
        Campo campo1 = comboBox.getValue();
        String risultato = "";
        for(Prenotazione s : prenotazioni){
            if(campo1.equals(s.getCampo())){
                String nomeUtente = s.getNomeUtente();
                int ora = s.getOra();
                risultato += "Nome Utente: " + nomeUtente + ", ora: " + ora + ", campo: " + campo1 + "\n";
            }
        }
        if(risultato.isEmpty()){
            risultato = "Nessuna prenotazione";
        }
        textArea.setText(risultato);
    }
}