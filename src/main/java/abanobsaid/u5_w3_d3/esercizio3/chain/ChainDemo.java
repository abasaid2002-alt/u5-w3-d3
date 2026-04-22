package abanobsaid.u5_w3_d3.esercizio3.chain;

public class ChainDemo {
    public static void main(String[] args) {

        Tenente tenente = new Tenente();
        Capitano capitano = new Capitano();
        Maggiore maggiore = new Maggiore();
        Colonnello colonnello = new Colonnello();
        Generale generale = new Generale();

        tenente.setSuperiore(capitano);
        capitano.setSuperiore(maggiore);
        maggiore.setSuperiore(colonnello);
        colonnello.setSuperiore(generale);

        System.out.println("=== GERARCHIA MILITARE ===");
        tenente.stampaInfo();
        capitano.stampaInfo();
        maggiore.stampaInfo();
        colonnello.stampaInfo();
        generale.stampaInfo();

        System.out.println("=== TEST CHAIN OF RESPONSIBILITY ===");

        tenente.verificaStipendio(500);
        tenente.verificaStipendio(1500);
        tenente.verificaStipendio(2500);
        tenente.verificaStipendio(3500);
        tenente.verificaStipendio(4500);
        tenente.verificaStipendio(6000);
    }
}