package abanobsaid.u5_w3_d3.esercizio2.composite;

import java.util.ArrayList;
import java.util.List;

public class Libro implements ElementoLibro {

    private String titolo;
    private double prezzo;
    private List<String> autori = new ArrayList<>();
    private List<ElementoLibro> elementi = new ArrayList<>();

    public Libro(String titolo, double prezzo) {
        this.titolo = titolo;
        this.prezzo = prezzo;
    }

    public String getTitolo() {
        return titolo;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public List<String> getAutori() {
        return autori;
    }

    public void aggiungiAutore(String autore) {
        autori.add(autore);
    }

    public void aggiungiElemento(ElementoLibro elemento) {
        elementi.add(elemento);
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
        System.out.println("========== LIBRO ==========");
        System.out.println("Titolo: " + titolo);
        System.out.println("Prezzo: " + prezzo + " euro");
        System.out.println("Autori: " + autori);
        System.out.println("Numero totale pagine: " + getNumeroPagine());

        for (ElementoLibro elemento : elementi) {
            elemento.stampa();
        }
    }
}