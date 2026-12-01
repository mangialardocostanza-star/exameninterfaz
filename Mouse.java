package exameninterfaz;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JList;

public class Mouse extends MouseAdapter {
    private final JList<Persona> lista;
    private final Runnable onSelect;

    public Mouse(JList<Persona> lista, Runnable onSelect) {
        this.lista = lista;
        this.onSelect = onSelect;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        if (lista.getSelectedIndex() != -1 && onSelect != null) {
            onSelect.run();
        }
    }
}