import java.awt.*;
import java.awt.event.MouseListener;
import java.awt.event.MouseEvent;
import javax.swing.JPanel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Gatherer;

class DrawPanel extends JPanel implements MouseListener {

    private Deck deck;
    private Card[][] cardGrid;
    private ArrayList<Button> buttons = new ArrayList<Button>();

    public DrawPanel() {
        playAgain();
        buttons.add(new Button(new Rectangle(325, 20, 125, 30), "REPLACE CARDS", this::replaceCards));
        buttons.add(new Button(new Rectangle(100, 300, 125, 30), "PLAY AGAIN", this::playAgain));

        this.addMouseListener(this);
    }

    public void refreshGrid() {
        if (deck.getCards().size() >= 9) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    cardGrid[i][j] = deck.getRandomCard();
                }
            }
        }
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int offX = 50;
        int offY = 10;
        int wid = 100;
        int height = 100;
        for (Button button : buttons) {
            ((Graphics2D) g).draw(button.getHitbox());
            Rectangle rect = button.getHitbox();
            String text = button.getText();
            FontMetrics metrics = g.getFontMetrics(g.getFont());

            int x = rect.x + (rect.width - metrics.stringWidth(text)) / 2;
            int y = rect.y + ((rect.height - metrics.getHeight()) / 2) + metrics.getAscent();
            g.drawString(text, x, y);
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Card card = cardGrid[i][j];
                int x = offX + wid * j;
                int y = offY + height * i;
                card.setHitbox(new Rectangle(x, y, 64, 64));
                if (card.isVisibleHitbox()) {
                    g.drawRect(x, y, 64, 64);
                }
                g.drawImage(card.getImage(), x, y, null);
            }
        }
        if (deck.getCards().isEmpty() && !anyValid()) {
            g.drawString("YOU WIN!", offX, 400);
        }
        else if (!anyValid()) {
            g.drawString("No valid moves! GAME OVER!", offX, 400);
        }
        g.drawString("Number of cards left: " + deck.getCards().size(), offX, 425);

    }

    public int getRank(Card card) {
        List<String> ranks = Arrays.asList("A,02,03,04,05,06,07,08,09,10,J,Q,K".split(","));
        return ranks.indexOf(card.getValue()) + 1;
    }

    private boolean validSelection() {
        ArrayList<Integer> selected = new ArrayList<Integer>();
        for (Card[] row : cardGrid) {
            for (Card otherCard : row) {
                if (otherCard.isVisibleHitbox()) {
                    selected.add(getRank(otherCard));
                }
            }
        }
        if (selected.size() == 2) {
            int sum = 0;
            for (int val : selected) {
                sum += val;
            }
            return sum == 11;
        } else if (selected.size() == 3) {
            return selected.contains(11) && selected.contains(12) && selected.contains(13);
        }
        return false;
    }

    public boolean anyValid() {
        ArrayList<Integer> values = new ArrayList<Integer>();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                values.add(getRank(cardGrid[i][j]));
            }
        }
        for (int i = 0; i < 8; i++) {
            int val1 = values.get(i);
            for (int j = i + 1; j < 9; j++) {
                int val2 = values.get(j);
                    if (val1 + val2 == 11) {
                        return true;
                    }
                }
            }
        return values.contains(11) && values.contains(12) && values.contains(13);
    }

    public void mousePressed(MouseEvent e) {
        // refreshGrid();
        // cardGrid[(e.getY() - 10) / 64][(e.getX() - 50) / 64] = deck.getRandomCard();
        int button = e.getButton();
        for (Button b : buttons) {
            if (b.getHitbox().contains(e.getPoint())) {
                b.press();
                return;
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                Card card = cardGrid[i][j];
                if (card.getHitbox().contains(e.getPoint())) {
//                    if (button == 1  && !deck.getCards().isEmpty()) {
//                        if (validSelection()) {
//                            System.out.println("valid!");
//
//                        }
//                        Card newCard = deck.getRandomCard();
//                        cardGrid[i][j] = newCard;
//                        newCard.setVisibleHitbox(card.isVisibleHitbox());
                    card.setVisibleHitbox(!card.isVisibleHitbox());
                }
            }
        }
    }

    public void replaceCards() {
        if (validSelection()) {
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    Card card = cardGrid[i][j];
                    if (card.isVisibleHitbox()) {
                        cardGrid[i][j] = deck.getRandomCard();
                    }
                }
            }
        }
    }

    public void playAgain() {
        deck = new Deck();
        cardGrid = new Card[3][3];
        refreshGrid();
    }

    public void mouseReleased(MouseEvent e) { }
    public void mouseEntered(MouseEvent e) { }
    public void mouseExited(MouseEvent e) { }
    public void mouseClicked(MouseEvent e) { }
}