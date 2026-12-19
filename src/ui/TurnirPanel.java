package ui;

import model.*;
import service.Kup;
import service.Strijelci;
import service.Tabela;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class TurnirPanel extends JPanel {
    private final GlavniProzor glavni;
    private final Turnir turnir;
    private final boolean uredjuje = Aplikacija.organizator();
    private final Tabela tabelaSvc = new Tabela();
    private final Kup kupSvc = new Kup();
    private final Strijelci strijelciSvc = new Strijelci();
    private final JLabel status = new JLabel(" ");

    private DefaultTableModel tabelaModel, rasporedModel;
    private JTable rasporedTabela;
    private JSpinner golD, golG;

    private DefaultTableModel kupModel;
    private JTable kupTabela;
    private KupPanel sema;
    private final List<KupPar> kupRedovi = new ArrayList<>();
    private final JLabel prvaLabel = new JLabel(Aplikacija.t("Izaberi par u tabeli iznad", "Select a pair in the table above"));
    private final JLabel uvLabel = new JLabel(" ");
    private final JLabel kupInfo = new JLabel(" ");
    private JSpinner prvaD, prvaG, uvD, uvG;
    private JCheckBox uvOdigran;
    private JComboBox<Object> penaliBox;

    private DefaultTableModel strijelciModel;
    private JTable strijelciTabela;
    private final List<Strijelac> strijelciRedovi = new ArrayList<>();

    public TurnirPanel(GlavniProzor glavni, Turnir turnir) {
        this.glavni = glavni;
        this.turnir = turnir;
        setLayout(new BorderLayout(14, 14));
        setBackground(UIStil.pozadina());
        setBorder(BorderFactory.createEmptyBorder(20, 22, 20, 22));

        // Zeleni baner s nazivom turnira
        UIStil.Dugme nazad = new UIStil.Dugme("← " + Aplikacija.t("Nazad", "Back"),
                new Color(255, 255, 255, 42), new Color(255, 255, 255, 84), Color.WHITE, 14);
        nazad.addActionListener(e -> glavni.prikaziDashboard());
        JLabel naslov = new JLabel(turnir.getNaziv());
        naslov.setFont(naslov.getFont().deriveFont(Font.BOLD, 26f));
        naslov.setForeground(Color.WHITE);
        JLabel podnaslov = new JLabel(turnir.getSport() + "  •  " + (turnir.isKup() ? "Kup" : "Liga")
                + "  •  " + turnir.getEkipe().size() + " " + Aplikacija.t("učesnika", "participants")
                + (turnir.isUzvratne() ? "  •  " + Aplikacija.t("uzvratne utakmice", "return legs") : ""));
        podnaslov.setForeground(new Color(205, 232, 219));
        JPanel naslovi = new JPanel(new GridLayout(0, 1, 0, 4));
        naslovi.setOpaque(false);
        naslovi.add(naslov);
        naslovi.add(podnaslov);

        UIUkras.Gradijent vrh = new UIUkras.Gradijent(22);
        vrh.setLayout(new BorderLayout(18, 0));
        vrh.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 24));
        vrh.add(nazad, BorderLayout.WEST);
        vrh.add(naslovi, BorderLayout.CENTER);

        JTabbedPane tabovi = new JTabbedPane();
        if (turnir.isKup()) {
            sema = new KupPanel(turnir);
            tabovi.add("Kup", napraviKupTab());
            tabovi.add(Aplikacija.t("Šema", "Bracket"), sema);
        } else {
            tabovi.add(Aplikacija.t("Tabela", "Table"), napraviTabelaTab());
            tabovi.add(Aplikacija.t("Raspored", "Fixtures"), napraviRasporedTab());
        }
        tabovi.add(Aplikacija.t("Strijelci", "Top scorers"), napraviStrijelciTab());

        status.setFont(status.getFont().deriveFont(Font.BOLD, 15f));
        status.setForeground(UIStil.akcent());

        add(vrh, BorderLayout.NORTH);
        add(tabovi, BorderLayout.CENTER);
        add(status, BorderLayout.SOUTH);
        osvjezi();
    }

    private static DefaultTableModel model(String... kolone) {
        return new DefaultTableModel(kolone, 0) {
            @Override
            public boolean isCellEditable(int r, int c) { return false; }
        };
    }

    private static JSpinner brojac() {
        return new JSpinner(new SpinnerNumberModel(0, 0, 99, 1));
    }

    private static int vrijednost(JSpinner s) { return (Integer) s.getValue(); }

    private boolean bezNerijesenog() {
        return turnir.getSport().equals("Košarka") || turnir.getSport().equals("Stoni tenis");
    }

    private JComponent napraviTabelaTab() {
        tabelaModel = model("#", Aplikacija.t("Ekipa", "Team"), "OU", "P", "N", "I", "GD", "GP", "GR", "Bod");
        JTable t = new JTable(tabelaModel);
        UIStil.stilizujTabelu(t);
        UIUkras.rangKolona(t, 0);
        UIUkras.centriraj(t, 2, 3, 4, 5, 6, 7);
        UIUkras.golRazlika(t, 8);
        UIUkras.istaknuta(t, 9);
        JScrollPane s = new JScrollPane(t);
        s.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        return s;
    }

    private JComponent napraviRasporedTab() {
        rasporedModel = model(Aplikacija.t("Kolo", "Round"), Aplikacija.t("Domaćin", "Home"),
                Aplikacija.t("Gost", "Away"), Aplikacija.t("Rezultat", "Result"));
        rasporedTabela = new JTable(rasporedModel);
        rasporedTabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        UIStil.stilizujTabelu(rasporedTabela);

        golD = brojac();
        golG = brojac();
        UIStil.Dugme sacuvaj = UIStil.primarno(Aplikacija.t("Sačuvaj rezultat", "Save result"));

        rasporedTabela.getSelectionModel().addListSelectionListener(e -> {
            int r = rasporedTabela.getSelectedRow();
            if (r >= 0 && r < turnir.getUtakmice().size()) {
                Utakmica u = turnir.getUtakmice().get(r);
                golD.setValue(u.isOdigrana() ? u.getGolDomaci() : 0);
                golG.setValue(u.isOdigrana() ? u.getGolGost() : 0);
            }
        });
        sacuvaj.addActionListener(e -> {
            int r = rasporedTabela.getSelectedRow();
            if (r < 0) {
                Aplikacija.poruka(Aplikacija.t("Izaberi utakmicu.", "Select a match."));
                return;
            }
            int a = vrijednost(golD), b = vrijednost(golG);
            if (a == b && bezNerijesenog()) {
                Aplikacija.poruka(Aplikacija.t("U ovom sportu nema neriješenog rezultata.",
                        "A draw is not possible in this sport."));
                return;
            }
            turnir.getUtakmice().get(r).unesiRezultat(a, b);
            Aplikacija.sacuvaj();
            osvjezi();
        });

        UIStil.Kartica forma = new UIStil.Kartica(14);
        forma.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        forma.add(new JLabel(Aplikacija.t("Rezultat:", "Result:")));
        forma.add(golD);
        forma.add(new JLabel(":"));
        forma.add(golG);
        forma.add(sacuvaj);
        if (!uredjuje) {
            golD.setEnabled(false);
            golG.setEnabled(false);
            sacuvaj.setEnabled(false);
        }
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);
        JScrollPane s = new JScrollPane(rasporedTabela);
        s.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        p.add(s, BorderLayout.CENTER);
        p.add(forma, BorderLayout.SOUTH);
        return p;
    }

    private void osvjeziLigu() {
        tabelaModel.setRowCount(0);
        int i = 1;
        for (RedTabele r : tabelaSvc.izracunaj(turnir)) {
            tabelaModel.addRow(new Object[]{i++, r.getEkipa(), r.getOdigrano(), r.getPobjede(),
                    r.getNerijeseno(), r.getPorazi(), r.getGolDati(), r.getGolPrimljeni(),
                    r.getGolRazlika(), r.getBodovi()});
        }
        int izabrani = rasporedTabela.getSelectedRow();
        rasporedModel.setRowCount(0);
        for (Utakmica u : turnir.getUtakmice()) {
            rasporedModel.addRow(new Object[]{u.getKolo(), u.getDomaci(), u.getGost(),
                    u.isOdigrana() ? u.getGolDomaci() + " : " + u.getGolGost() : "-"});
        }
        if (izabrani >= 0 && izabrani < rasporedModel.getRowCount()) {
            rasporedTabela.setRowSelectionInterval(izabrani, izabrani);
        }
    }

    private JComponent napraviKupTab() {
        kupModel = model(Aplikacija.t("Kolo", "Round"), Aplikacija.t("Par", "Pair"),
                Aplikacija.t("Prva utakmica", "First leg"), Aplikacija.t("Uzvrat", "Second leg"),
                Aplikacija.t("Ukupno", "Aggregate"), Aplikacija.t("Prolazi", "Advances"));
        kupTabela = new JTable(kupModel);
        kupTabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        UIStil.stilizujTabelu(kupTabela);

        prvaD = brojac();
        prvaG = brojac();
        uvD = brojac();
        uvG = brojac();
        uvOdigran = new JCheckBox(Aplikacija.t("Uzvrat odigran", "Second leg played"));
        penaliBox = new JComboBox<>();
        penaliBox.setPrototypeDisplayValue("Naziv ekipe/igrača mora stati ovdje");
        UIStil.Dugme sacuvaj = UIStil.primarno(Aplikacija.t("Sačuvaj rezultat", "Save result"));
        UIStil.Dugme sljedece = UIStil.sekundarno(Aplikacija.t("Izvuci sljedeće kolo", "Draw next round"));

        kupTabela.getSelectionModel().addListSelectionListener(e -> ucitajPar());
        sacuvaj.addActionListener(e -> sacuvajPar());
        sljedece.addActionListener(e -> {
            if (kupSvc.sljedeceKolo(turnir)) {
                Aplikacija.sacuvaj();
                osvjezi();
            } else if (kupSvc.pobjednikTurnira(turnir) != null) {
                Aplikacija.poruka(Aplikacija.t("Turnir je završen.", "The tournament is over."));
            } else {
                Aplikacija.poruka(Aplikacija.t("Prvo unesi rezultate svih parova u trenutnom kolu.",
                        "Enter the results of all pairs in the current round first."));
            }
        });

        JPanel red1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        red1.setOpaque(false);
        red1.add(prvaLabel); red1.add(prvaD); red1.add(new JLabel(":")); red1.add(prvaG);

        JPanel red2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        red2.setOpaque(false);
        red2.add(uvLabel); red2.add(uvD); red2.add(new JLabel(":")); red2.add(uvG); red2.add(uvOdigran);

        JPanel red3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        red3.setOpaque(false);
        red3.add(new JLabel(Aplikacija.t("Ako je ukupno neriješeno, pobjednik (penali/produžetak):",
                "If the aggregate is level, winner (penalties/extra time):")));
        red3.add(penaliBox);

        JPanel red4 = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        red4.setOpaque(false);
        red4.add(sacuvaj); red4.add(sljedece);

        UIStil.Kartica forma = new UIStil.Kartica(14);
        forma.setLayout(new BoxLayout(forma, BoxLayout.Y_AXIS));
        forma.add(red1);
        if (turnir.isUzvratne()) forma.add(red2);
        forma.add(red3);
        forma.add(red4);
        forma.add(kupInfo);

        if (!uredjuje) {
            for (Component c : new Component[]{prvaD, prvaG, uvD, uvG, uvOdigran, penaliBox, sacuvaj, sljedece}) {
                c.setEnabled(false);
            }
        }

        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);
        JScrollPane s = new JScrollPane(kupTabela);
        s.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        p.add(s, BorderLayout.CENTER);
        p.add(forma, BorderLayout.SOUTH);
        return p;
    }

    private void ucitajPar() {
        int r = kupTabela.getSelectedRow();
        if (r < 0 || r >= kupRedovi.size()) return;
        KupPar p = kupRedovi.get(r);
        prvaLabel.setText(Aplikacija.t("Prva utakmica: ", "First leg: ") + p.getEkipa1() + " - " + p.getEkipa2() + "  ");
        prvaD.setValue(p.getPrva().isOdigrana() ? p.getPrva().getGolDomaci() : 0);
        prvaG.setValue(p.getPrva().isOdigrana() ? p.getPrva().getGolGost() : 0);
        if (p.getUzvrat() != null) {
            uvLabel.setText(Aplikacija.t("Uzvrat: ", "Second leg: ") + p.getEkipa2() + " - " + p.getEkipa1() + "  ");
            uvD.setValue(p.getUzvrat().isOdigrana() ? p.getUzvrat().getGolDomaci() : 0);
            uvG.setValue(p.getUzvrat().isOdigrana() ? p.getUzvrat().getGolGost() : 0);
            uvOdigran.setSelected(p.getUzvrat().isOdigrana());
        }
        penaliBox.removeAllItems();
        penaliBox.addItem("-");
        penaliBox.addItem(p.getEkipa1());
        penaliBox.addItem(p.getEkipa2());
        if (p.getPobjednikPenala() != null) penaliBox.setSelectedItem(p.getPobjednikPenala());
    }

    private void sacuvajPar() {
        int r = kupTabela.getSelectedRow();
        if (r < 0 || r >= kupRedovi.size()) {
            Aplikacija.poruka(Aplikacija.t("Izaberi par.", "Select a pair."));
            return;
        }
        KupPar p = kupRedovi.get(r);
        KupKolo zadnje = kupSvc.posljednjeKolo(turnir);
        if (!zadnje.getParovi().contains(p)) {
            Aplikacija.poruka(Aplikacija.t("Rezultati se mogu mijenjati samo u posljednjem kolu.",
                    "Results can only be changed in the latest round."));
            return;
        }
        p.getPrva().unesiRezultat(vrijednost(prvaD), vrijednost(prvaG));
        if (p.getUzvrat() != null && uvOdigran.isSelected()) {
            p.getUzvrat().unesiRezultat(vrijednost(uvD), vrijednost(uvG));
        }
        Object izbor = penaliBox.getSelectedItem();
        if (p.sveOdigrano() && p.getGolovi1() == p.getGolovi2() && izbor instanceof Ekipa) {
            p.setPobjednikPenala((Ekipa) izbor);
        } else {
            p.setPobjednikPenala(null);
        }
        if (p.sveOdigrano() && !p.zavrsen()) {
            Aplikacija.poruka(Aplikacija.t("Ukupni rezultat je neriješen. Izaberi pobjednika (penali/produžetak).",
                    "The aggregate is level. Select the winner (penalties/extra time)."));
        }
        Aplikacija.sacuvaj();
        osvjezi();
    }

    private void osvjeziKup() {
        int izabrani = kupTabela.getSelectedRow();
        kupRedovi.clear();
        kupModel.setRowCount(0);
        StringBuilder slobodni = new StringBuilder();
        for (KupKolo k : turnir.getKupKola()) {
            if (k.getSlobodna() != null) {
                slobodni.append(Aplikacija.t("Slobodan prolaz (kolo ", "Bye (round "))
                        .append(k.getBroj()).append("): ").append(k.getSlobodna()).append("   ");
            }
            for (KupPar p : k.getParovi()) {
                kupRedovi.add(p);
                String prva = p.getPrva().isOdigrana()
                        ? p.getPrva().getGolDomaci() + ":" + p.getPrva().getGolGost() : "-";
                String uvrat = p.getUzvrat() == null ? "/"
                        : (p.getUzvrat().isOdigrana()
                        ? p.getUzvrat().getGolGost() + ":" + p.getUzvrat().getGolDomaci() : "-");
                String ukupno = p.sveOdigrano() ? p.getGolovi1() + ":" + p.getGolovi2() : "-";
                Ekipa pobj = p.getPobjednik();
                kupModel.addRow(new Object[]{k.getBroj(), p.getEkipa1() + " - " + p.getEkipa2(),
                        prva, uvrat, ukupno, pobj == null ? "-" : pobj});
            }
        }
        kupInfo.setText(slobodni.length() == 0 ? " " : slobodni.toString());
        if (izabrani >= 0 && izabrani < kupModel.getRowCount()) {
            kupTabela.setRowSelectionInterval(izabrani, izabrani);
        }
    }

    private JComponent napraviStrijelciTab() {
        strijelciModel = model("#", Aplikacija.t("Igrač", "Player"), Aplikacija.t("Ekipa", "Team"),
                Aplikacija.t("Golovi", "Goals"));
        strijelciTabela = new JTable(strijelciModel);
        strijelciTabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        UIStil.stilizujTabelu(strijelciTabela);

        JTextField ime = new JTextField(14);
        UIStil.stilizujPolje(ime);
        JComboBox<Ekipa> ekipaBox = new JComboBox<>(turnir.getEkipe().toArray(new Ekipa[0]));
        UIStil.Dugme plus = UIStil.primarno("+ " + Aplikacija.t("Gol", "Goal"));
        UIStil.Dugme minus = UIStil.opasno("- " + Aplikacija.t("Gol", "Goal"));

        plus.addActionListener(e -> {
            String i = ime.getText().trim();
            if (i.isEmpty() || ekipaBox.getSelectedItem() == null) {
                Aplikacija.poruka(Aplikacija.t("Upiši ime igrača i izaberi ekipu.",
                        "Enter the player's name and select a team."));
                return;
            }
            strijelciSvc.dodajGol(turnir, i, (Ekipa) ekipaBox.getSelectedItem());
            Aplikacija.sacuvaj();
            osvjezi();
        });
        minus.addActionListener(e -> {
            int r = strijelciTabela.getSelectedRow();
            if (r < 0 || r >= strijelciRedovi.size()) return;
            strijelciSvc.ukloniGol(turnir, strijelciRedovi.get(r));
            Aplikacija.sacuvaj();
            osvjezi();
        });

        UIStil.Kartica forma = new UIStil.Kartica(14);
        forma.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        forma.add(new JLabel(Aplikacija.t("Igrač:", "Player:")));
        forma.add(ime);
        forma.add(ekipaBox);
        forma.add(plus);
        forma.add(minus);
        if (!uredjuje) {
            ime.setEnabled(false);
            ekipaBox.setEnabled(false);
            plus.setEnabled(false);
            minus.setEnabled(false);
        }
        JPanel p = new JPanel(new BorderLayout(10, 10));
        p.setOpaque(false);
        JScrollPane s = new JScrollPane(strijelciTabela);
        s.setBorder(BorderFactory.createLineBorder(UIStil.border(), 1, true));
        p.add(s, BorderLayout.CENTER);
        p.add(forma, BorderLayout.SOUTH);
        return p;
    }

    private void osvjeziStrijelce() {
        strijelciModel.setRowCount(0);
        strijelciRedovi.clear();
        int i = 1;
        for (Strijelac s : strijelciSvc.rangLista(turnir)) {
            strijelciRedovi.add(s);
            strijelciModel.addRow(new Object[]{i++, s.getIme(), s.getEkipa(), s.getGolovi()});
        }
    }

    private void osvjezi() {
        if (turnir.isKup()) osvjeziKup();
        else osvjeziLigu();
        osvjeziStrijelce();
        if (sema != null) sema.osvjezi();
        Ekipa p = Aplikacija.pobjednik(turnir);
        status.setText(p == null ? " " : "🏆 " + Aplikacija.t("Pobjednik turnira: ", "Tournament winner: ") + p);
    }
}