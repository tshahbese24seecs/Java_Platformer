package Main;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class Button extends MouseAdapter {

    private Rectangle bounds;
    private String message;
    private boolean hovering = false;
    private boolean clicked = false;
    private boolean pressed = false;

    public Button(int posX, int posY, String message, int width, int height) {
        this.message = message;
        this.bounds = new Rectangle(posX, posY, width, height);
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        Point mousePos = e.getPoint();
        hovering = bounds.contains(mousePos);
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        mouseMoved(e);
    }

    @Override
    public void mouseExited(MouseEvent e) {
        hovering = false;
        pressed = false;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        Point clickPoint = e.getPoint();
        if (bounds.contains(clickPoint)) {
            clicked = true;
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if (bounds.contains(e.getPoint())) {
            pressed = true;
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (pressed && bounds.contains(e.getPoint())) {
            clicked = true;
        }
        pressed = false;
    }

    public void draw(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;

        if (pressed) {
            g2d.setColor(Color.DARK_GRAY);
        } else if (hovering) {
            g2d.setColor(Color.BLUE);
        } else {
            g2d.setColor(Color.GRAY);
        }

        g2d.fill(bounds);
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Courier New", Font.BOLD, 18));

        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(message);
        int textHeight = fm.getHeight();

        int textX = bounds.x + (bounds.width - textWidth) / 2;
        int textY = bounds.y + (bounds.height - textHeight) / 2 + fm.getAscent();

        g2d.drawString(message, textX, textY);
    }

    public boolean isClicked() {
        return clicked;
    }

    public void resetClicked() {
        clicked = false;
    }

}
