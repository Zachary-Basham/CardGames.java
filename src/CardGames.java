import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Scanner;
public class CardGames {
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
        faces.put(1,"Ace");
        faces.put(11, "Jack");
        faces.put(12, "Queen");
        faces.put(13, "King");
        for (int i = 0; i < 4; i++) {
            for (int j = 1; j <= 13; j++) {
                if (j <= 10 && j != 1) {
                    deck.add(j+ " " + suits.get(i));
                }
                if (j > 10 || j == 1) {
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
    public static void discard(ArrayList<String> hand, ArrayList<String> discard, String card) {
        hand.remove(hand.indexOf(card));
        discard.add(card);
    }
    public static void shuffle(ArrayList<String> discard, ArrayList<String> deck) {
        for (int i = 0; i < discard.size(); i++) {
            deck.add(discard.get(i));
            discard.remove(i);
        }
        Collections.shuffle(deck);
    }
    public static String getValue(String card) {
        String value = "";
        try(Scanner scanner = new Scanner(card)) {
            value = scanner.next();
        }
        return value;
    }
    public static String getSuit(String card) {
        String suit = "";
        try(Scanner scanner = new Scanner(card)) {
            scanner.next();
            suit = scanner.next();
        }
        return suit;
    }
}
