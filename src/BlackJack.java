import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class BlackJack {
    static ArrayList<String> deck = CardGames.createDeck();
    static ArrayList<String> discard = new ArrayList<>();
    static ArrayList<String> hand = new ArrayList<>();
    static boolean playing;
    static int value = 0;
    static int score = 0;
    public static void main(String[] args) {
        boolean playing = true;
        try(Scanner scanner = new Scanner(System.in)) {
            while (true) {
                value = 0;
                CardGames.discardHand(hand, discard);
                CardGames.draw(deck,hand);
                CardGames.draw(deck,hand);
                System.out.print(hand.get(0) + " ");
                System.out.println(hand.get(1));
                value += values().get(CardGames.getValue(hand.get(0)));
                value += values().get(CardGames.getValue(hand.get(1)));
                if (value != 21) {
                    while (playing) {
                        action(scanner.nextLine());
                    }
                } else {
                    System.out.println("You Win!!");
                }
            }
        }
    }
    public static HashMap<String, Integer> values() {
        HashMap<String, Integer> values = new HashMap<>();
        values.put("A",11);
        values.put("2",2);
        values.put("3",3);
        values.put("4",4);
        values.put("5",5);
        values.put("6",6);
        values.put("7",7);
        values.put("8",8);
        values.put("9",9);
        values.put("10",10);
        values.put("J",10);
        values.put("Q",10);
        values.put("K",10);
        return values;
    }
    public static void action(String string) {
        if (string.equalsIgnoreCase("hit")) {
            CardGames.draw(deck,hand);
            value += values().get(CardGames.getValue(hand.get(hand.size()-1)));
            for (int i = 0; i < hand.size(); i++) {
                System.out.print(hand.get(i));
                System.out.print(" ");
            }
            System.out.println("");
            if (value == 21) {
                playing = false;
                System.out.println("You Win!!");
            } else if (value > 21) {
                playing = false;
                System.out.println("Bust");
            }
        } else if (string.equalsIgnoreCase("stay")) {
            playing = false;
            System.out.println(value);
            System.out.println("");
            score = value;
            dealer();
        }
    }
    public static void dealer() {
        CardGames.discardHand(hand,discard);
        value = 0;
        CardGames.draw(deck,hand);
        CardGames.draw(deck,hand);
        value += values().get(CardGames.getValue(hand.get(0)));
        value += values().get(CardGames.getValue(hand.get(1)));
        System.out.print(hand.get(0) + " ");
        System.out.println(hand.get(1));
        playing = true;
        while (value < score && playing) {
            action("hit");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        if (score <= value) {
            System.out.println("You Lose");
        } else if (score > value) {
            System.out.println("You Win!!");
        }
    }
}
