import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
public class CardGames {
    public static void main(String[] args) throws Exception {
        ArrayList<String> deck = new ArrayList<>();
        ArrayList<String> hand = new ArrayList<>();
        ArrayList<String> discard = new ArrayList<>();
        createDeck(deck);
    }
    public static void createDeck(ArrayList<String> deck) {
        HashMap<Integer, String> suits = new HashMap<>();
        HashMap<Integer, String> faces = new HashMap<>();
        // suits.put(0, "♠");
        // suits.put(1, "♣");
        // suits.put(2, "♥");
        // suits.put(3, "♦");
        suits.put(0, "Spades");
        suits.put(1, "Clubs");
        suits.put(2, "Hearts");
        suits.put(3, "Diamonds");
        faces.put(11, "Jack");
        faces.put(12, "Queen");
        faces.put(13, "King");
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j <= 13; j++) {
                if (j <= 10) {
                    deck.add(j+ " " + suits.get(i));
                }
                if (j > 10) {
                    deck.add(faces.get(j)+ " " + suits.get(i));
                }
            }
        }
        Collections.shuffle(deck);
    }
    public static void draw(ArrayList<String> deck, ArrayList<String> hand) {
        String card = deck.get(1);
        deck.remove(1);
        hand.add(card);
    }
}
