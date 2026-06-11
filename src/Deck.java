import java.util.ArrayList;

public class Deck {
    private ArrayList<Card> cards = new ArrayList<Card>();

    public Deck() {
        for (String suit : "clubs,diamonds,hearts,spades".split(",")) {
            for (String value : "A,02,03,04,05,06,07,08,09,10,J,Q,K".split(",")) {
                cards.add(new Card(suit, value));
            }
        }
//        for (int i = 0; i < 43; i++) {
//            getRandomCard();
//        }
    }

    public Card getRandomCard() {
        if (cards.isEmpty()) {
            return new Card("clubs", "14");
        }
        int index = (int) (Math.random() * cards.size());
        Card drawn = cards.get(index);
        cards.remove(index);
        return drawn;
    }

    public ArrayList<Card> getCards() {
        return cards;
    }
}
