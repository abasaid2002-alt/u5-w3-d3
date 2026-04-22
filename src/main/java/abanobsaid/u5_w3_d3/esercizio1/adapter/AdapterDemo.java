package abanobsaid.u5_w3_d3.esercizio1.adapter;

import java.util.Calendar;
import java.util.GregorianCalendar;

public class AdapterDemo {
    public static void main(String[] args) {

        Info info = new Info();
        info.setNome("Abanob");
        info.setCognome("Said");
        info.setDataDiNascita(new GregorianCalendar(2002, Calendar.APRIL, 11).getTime());

        InfoAdapter adapter = new InfoAdapter(info);

        UserData userData = new UserData();
        userData.getData(adapter);

        System.out.println("=== ESERCIZIO 1 - ADAPTER ===");
        System.out.println("Nome completo: " + userData.getNomeCompleto());
        System.out.println("Età: " + userData.getEta());
        System.out.println(userData);
    }
}