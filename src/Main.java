import model.*;
import service.*;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Turnir t = new Turnir("Zimska liga", "Mali fudbal", false, true);
        for (String ime : new String[]{"A", "B", "C", "D"}) {
            t.dodajEkipu(new Ekipa("Ekipa " + ime));
        }

        new RasporedLige().napraviLigu(t);
        for (Utakmica u : t.getUtakmice()) {
            System.out.println("Kolo " + u.getKolo() + ": " + u);
        }

        t.getUtakmice().get(0).unesiRezultat(3, 1);
        t.getUtakmice().get(1).unesiRezultat(2, 2);

        System.out.println();
        for (RedTabele r : new Tabela().izracunaj(t)) {
            System.out.println(r.getEkipa() + "  OU:" + r.getOdigrano()
                    + "  Bod:" + r.getBodovi() + "  GR:" + r.getGolRazlika());
        }
    }
}