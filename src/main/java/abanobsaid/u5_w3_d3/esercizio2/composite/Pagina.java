package abanobsaid.u5_w3_d3.esercizio2.composite;

public class Pagina implements ElementoLibro {

    private int numero;
    private String titolo;
    private String contenuto;

    public Pagina(int numero, String titolo, String contenuto) {
        this.numero = numero;
        this.titolo = titolo;
        this.contenuto = contenuto;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitolo() {
        return titolo;
    }

    public String getContenuto() {
        return contenuto;
    }

    @Override
    public int getNumeroPagine() {
        return 1;
    }

    @Override
    public void stampa() {
        System.out.println("----- PAGINA -----");
        System.out.println("Numero: " + numero);
        System.out.println("Titolo: " + titolo);
        System.out.println("Contenuto: " + contenuto);
        System.out.println("Numero pagine: " + getNumeroPagine());
    }
}