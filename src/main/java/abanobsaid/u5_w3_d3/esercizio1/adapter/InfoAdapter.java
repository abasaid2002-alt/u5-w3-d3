package abanobsaid.u5_w3_d3.esercizio1.adapter;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;

public class InfoAdapter implements DataSource {

    private Info info;

    public InfoAdapter(Info info) {
        this.info = info;
    }

    @Override
    public String getNomeCompleto() {
        String nome = info.getNome() != null ? info.getNome() : "";
        String cognome = info.getCognome() != null ? info.getCognome() : "";
        return (nome + " " + cognome).trim();
    }

    @Override
    public int getEta() {
        Date dataNascita = info.getDataDiNascita();

        if (dataNascita == null) {
            return 0;
        }

        LocalDate nascita = dataNascita.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        return Period.between(nascita, LocalDate.now()).getYears();
    }
}