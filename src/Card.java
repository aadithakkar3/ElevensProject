import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.awt.Rectangle;
import java.io.File;
import java.io.IOException;

public class Card {
    private String suit;
    private String value;
    private String imageFileName;
    private BufferedImage image;
    private Rectangle hitbox;
    private boolean visibleHitbox;

    public Card(String suit, String value) {
        this.suit = suit;
        this.value = value;
        this.imageFileName = "card_"+suit+"_"+value+".png";
        this.image = readImage();
        this.visibleHitbox = false;
    }


    public String getSuit() {
        return suit;
    }


    public String getValue() {
        return value;
    }

    public String getImageFileName() {
        return imageFileName;
    }

    public String toString() {
        return suit + " " + value;
    }


    public BufferedImage getImage() {
        return image;
    }

    public BufferedImage readImage() {
        try {
            BufferedImage image;
            image = ImageIO.read(new File("images/" + imageFileName));
            return image;
        }
        catch (IOException e) {
            System.out.println(e);
            return null;
        }
    }

    public Rectangle getHitbox() {
        return hitbox;
    }

    public void setHitbox(Rectangle newHitbox) {
        hitbox = newHitbox;
    }

    public boolean isVisibleHitbox() {
        return visibleHitbox;
    }

    public void setVisibleHitbox(boolean visible) {
        visibleHitbox = visible;
    }



}