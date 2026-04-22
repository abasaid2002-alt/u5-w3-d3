package abanobsaid.u5_w3_d3.esercizio2.composite;

import java.util.ArrayList;
import java.util.List;

public class Sezione implements ElementoLibro {

    private String titolo;
    private List<ElementoLibro> elementi = new ArrayList<>();

    public Sezione(String titolo) {
        this.titolo = titolo;
    }

    public String getTitolo() {
        return titolo;
    }

    public void aggiungiElemento(ElementoLibro elemento) {
        elementi.add(elemento);
    }

    public List<ElementoLibro> getElementi() {
        return elementi;
    }

    @Override
    public int getNumeroPagine() {
        int totale = 0;

        for (ElementoLibro elemento : elementi) {
            totale += elemento.getNumeroPagine();
        }

        return totale;
    }

    @Override
    public void stampa() {
        System.out.println("===== SEZIONE: " + titolo + " =====");
        System.out.println("Totale pagine sezione: " + getNumeroPagine());

        for (ElementoLibro elemento : elementi) {
            elemento.stampa();
        }
    }
}