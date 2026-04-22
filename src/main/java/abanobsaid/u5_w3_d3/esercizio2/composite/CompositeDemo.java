package abanobsaid.u5_w3_d3.esercizio2.composite;

public class CompositeDemo {
    public static void main(String[] args) {

        Pagina pagina1 = new Pagina(1, "Introduzione", "Questa è la prima pagina.");
        Pagina pagina2 = new Pagina(2, "Cos'è Java", "Java è un linguaggio orientato agli oggetti.");
        Pagina pagina3 = new Pagina(3, "Classi", "Le classi definiscono oggetti.");
        Pagina pagina4 = new Pagina(4, "Spring", "Spring è un framework Java.");
        Pagina pagina5 = new Pagina(5, "Conclusione", "Fine del libro.");

        Sezione sezioneBase = new Sezione("Concetti base");
        sezioneBase.aggiungiElemento(pagina1);
        sezioneBase.aggiungiElemento(pagina2);

        Sezione sottoSezioneJava = new Sezione("Approfondimento Java");
        sottoSezioneJava.aggiungiElemento(pagina3);
        sottoSezioneJava.aggiungiElemento(pagina4);

        Sezione sezioneAvanzata = new Sezione("Parte avanzata");
        sezioneAvanzata.aggiungiElemento(sottoSezioneJava);

        Libro libro = new Libro("Manuale Java", 29.99);
        libro.aggiungiAutore("Abanob Said");
        libro.aggiungiAutore("Mario Rossi");

        libro.aggiungiElemento(sezioneBase);
        libro.aggiungiElemento(sezioneAvanzata);
        libro.aggiungiElemento(pagina5);

        System.out.println("=== TEST 1: STAMPA PAGINA SINGOLA ===");
        pagina1.stampa();

        System.out.println();
        System.out.println("=== TEST 2: STAMPA SEZIONE ===");
        sezioneBase.stampa();

        System.out.println();
        System.out.println("=== TEST 3: STAMPA LIBRO INTERO ===");
        libro.stampa();

        System.out.println();
        System.out.println("=== TEST 4: CONTEGGIO PAGINE ===");
        System.out.println("Pagine sezioneBase: " + sezioneBase.getNumeroPagine());
        System.out.println("Pagine sezioneAvanzata: " + sezioneAvanzata.getNumeroPagine());
        System.out.println("Pagine libro: " + libro.getNumeroPagine());
    }
}