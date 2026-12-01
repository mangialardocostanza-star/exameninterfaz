package exameninterfaz;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Teclas implements KeyListener {
    private final Runnable onPrevious;
    private final Runnable onNext;

    public Teclas(Runnable onPrevious, Runnable onNext) {
        this.onPrevious = onPrevious;
        this.onNext = onNext;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && onPrevious != null) {
            onPrevious.run();
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && onNext != null) {
            onNext.run();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}