import ui.Aplikacija;

import javax.swing.SwingUtilities;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Aplikacija::pokreni);
    }
}
