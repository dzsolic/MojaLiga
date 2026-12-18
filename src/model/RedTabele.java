package model;

public class RedTabele {
    private Ekipa ekipa;
    private int odigrano, pobjede, nerijeseno, porazi;
    private int golDati, golPrimljeni, bodovi;

    public RedTabele(Ekipa ekipa) { this.ekipa = ekipa; }

    public void dodajRezultat(int dati, int primljeni, Turnir t) {
        odigrano++;
        golDati += dati;
        golPrimljeni += primljeni;
        if (dati > primljeni) {
            pobjede++;
            bodovi += t.getBodoviPobjeda();
        } else if (dati == primljeni) {
            nerijeseno++;
            bodovi += t.getBodoviNerijeseno();
        } else {
            porazi++;
            bodovi += t.getBodoviPoraz();
        }
    }

    public int getGolRazlika() { return golDati - golPrimljeni; }

    public Ekipa getEkipa() { return ekipa; }
    public int getOdigrano() { return odigrano; }
    public int getPobjede() { return pobjede; }
    public int getNerijeseno() { return nerijeseno; }
    public int getPorazi() { return porazi; }
    public int getGolDati() { return golDati; }
    public int getGolPrimljeni() { return golPrimljeni; }
    public int getBodovi() { return bodovi; }
}
