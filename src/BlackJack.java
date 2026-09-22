import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class BlackJack {
    static int value = 0;
    public static void main(String[] args) {
        HashMap<String, Integer> values = new HashMap<>();
        ArrayList<String> deck = new ArrayList<>();
        ArrayList<String> discard = new ArrayList<>();
        ArrayList<String> hand = new ArrayList<>();
        CardGames.createDeck(deck);
        CardGames.draw(deck,hand);
        CardGames.draw(deck,hand);
        System.out.print(hand.get(0) + " ");
        System.out.println(hand.get(1));
        boolean playing = true;
        try(Scanner scanner = new Scanner(System.in)) {
            while (playing) {
                
            }
        }
    }
    public static void setValues(HashMap<String, Integer> values) {
        values.put("Ace",11);
        values.put("2",2);
        values.put("3",3);
        values.put("4",4);
        values.put("5",5);
        values.put("6",6);
        values.put("7",7);
        values.put("8",8);
        values.put("9",9);
        values.put("10",10);
        values.put("Jack",10);
        values.put("Queen",10);
        values.put("King",10);
    }
    public static void action(String string, ArrayList<String> deck, ArrayList<String> hand,boolean playing) {
        if (string.equalsIgnoreCase("hit")) {
            CardGames.draw(deck,hand);
        } else if (string.equalsIgnoreCase("stay")) {

        }
    }
}
