package DeckOfCards;

import java.util.Random;

public class DeckOfCards {

    String[] suits = {"Clubs", "Diamonds", "Hearts", "Spades"};
    String[] ranks = {"2","3","4","5","6","7","8","9","10","Jack","Queen","King","Ace"};

    String[] deck = new String[52];

    public DeckOfCards() {
        int index = 0;
        for (String suit : suits) {
            for (String rank : ranks) {
                deck[index++] = rank + " of " + suit;
            }
        }
    }

    public void shuffle() {
        Random r = new Random();
        for (int i = 0; i < deck.length; i++) {
            int swap = r.nextInt(deck.length);
            String temp = deck[i];
            deck[i] = deck[swap];
            deck[swap] = temp;
        }
    }

    public void distribute() {
        String[][] players = new String[4][9];
        int index = 0;

        for (int i = 0; i < 4; i++) {
            System.out.println("Player " + (i+1) + " cards:");
            for (int j = 0; j < 9; j++) {
                players[i][j] = deck[index++];
                System.out.println(players[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        DeckOfCards d = new DeckOfCards();
        d.shuffle();
        d.distribute();
    }
}
