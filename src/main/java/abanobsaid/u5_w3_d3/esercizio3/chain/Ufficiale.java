package abanobsaid.u5_w3_d3.esercizio3.chain;

public abstract class Ufficiale {

    protected String grado;
    protected String funzione;
    protected int stipendio;
    protected Ufficiale superiore;

    public Ufficiale(String grado, String funzione, int stipendio) {
        this.grado = grado;
        this.funzione = funzione;
        this.stipendio = stipendio;
    }

    public void setSuperiore(Ufficiale superiore) {
        this.superiore = superiore;
    }

    public String getGrado() {
        return grado;
    }

    public String getFunzione() {
        return funzione;
    }

    public int getStipendio() {
        return stipendio;
    }

    public Ufficiale getSuperiore() {
        return superiore;
    }

    public void verificaStipendio(int importo) {
        if (this.stipendio >= importo) {
            System.out.println("Importo richiesto: " + importo);
            System.out.println("Primo ufficiale che percepisce almeno questa cifra:");
            System.out.println("Grado: " + grado);
            System.out.println("Funzione: " + funzione);
            System.out.println("Stipendio: " + stipendio);
            System.out.println("-----------------------------");
        } else if (superiore != null) {
            superiore.verificaStipendio(importo);
        } else {
            System.out.println("Importo richiesto: " + importo);
            System.out.println("Nessun ufficiale percepisce almeno questa cifra.");
            System.out.println("-----------------------------");
        }
    }

    public void stampaInfo() {
        System.out.println("Grado: " + grado);
        System.out.println("Funzione: " + funzione);
        System.out.println("Stipendio: " + stipendio);

        if (superiore != null) {
            System.out.println("Superiore: " + superiore.getGrado());
        } else {
            System.out.println("Superiore: nessuno");
        }

        System.out.println("-----------------------------");
    }
}