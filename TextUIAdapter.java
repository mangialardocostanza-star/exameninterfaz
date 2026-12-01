package exameninterfaz;

import java.awt.TextComponent;
import javax.swing.JLabel;
import javax.swing.text.JTextComponent;

public class TextUIAdapter {
    private TextComponent awtComponent;
    private JLabel label;
    private JTextComponent swingTextComponent;

    public TextUIAdapter(TextComponent awtComponent) {
        this.awtComponent = awtComponent;
    }

    public TextUIAdapter(JLabel label) {
        this.label = label;
    }

    public TextUIAdapter(JTextComponent swingTextComponent) {
        this.swingTextComponent = swingTextComponent;
    }

    public void setText(String text) {
        if (awtComponent != null) {
            awtComponent.setText(text);
        }
        if (label != null) {
            label.setText(text);
        }
        if (swingTextComponent != null) {
            swingTextComponent.setText(text);
        }
    }

    public String getText() {
        if (swingTextComponent != null) {
            return swingTextComponent.getText();
        }
        if (label != null) {
            return label.getText();
        }
        if (awtComponent != null) {
            return awtComponent.getText();
        }
        return "";
    }
}
