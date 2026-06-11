import java.awt.Rectangle;

public class Button {
    private Rectangle hitbox;
    private String text;
    private Runnable func;

    public Button(Rectangle hitbox, String text, Runnable func) {
        this.hitbox = hitbox;
        this.text = text;
        this.func = func;
    }

    public void press() {
        func.run();
    }

    public Rectangle getHitbox() {
        return hitbox;
    }

    public String getText() {
        return text;
    }
}
