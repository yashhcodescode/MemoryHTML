import java.util.*;

public class MemoryCardGame {

    static String[] cards = {
        "dragon","dragon","sword","sword",
        "shield","shield","potion","potion",
        "crown","crown","gem","gem",
        "castle","castle","ghost","ghost" };
    

    static boolean[] matched = new boolean[cards.length];
    static int moves = 0;

    public static void shuffleCards() {
        Random rand = new Random();

        for (int i = 0; i < cards.length; i++) {
            int j = rand.nextInt(cards.length);

            String temp = cards[i];
            cards[i] = cards[j];
            cards[j] = temp;
        }
    }

    public static void displayBoard() {
        for (int i = 0; i < cards.length; i++) {
            if (matched[i]) {
                System.out.print(cards[i] + "\t");
            } else {
                System.out.print(i + "\t");
            }

            if ((i + 1) % 4 == 0) {
                System.out.println();
            }
        }
    }

    public static boolean checkMatch(int first, int second) {
        return cards[first].equals(cards[second]);
    }

    public static boolean allMatched() {
        for (boolean m : matched) {
            if (!m) return false;
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        shuffleCards();

        System.out.println("Memory Card Matching Game");

        while (!allMatched()) {

            displayBoard();

            System.out.print("Select first card index: ");
            int first = sc.nextInt();

            System.out.print("Select second card index: ");
            int second = sc.nextInt();

            moves++;

            if (checkMatch(first, second)) {
                System.out.println("Match Found!");
                matched[first] = true;
                matched[second] = true;
            } else {
                System.out.println("Not a Match!");
            }

            System.out.println("Moves: " + moves);
        }

        System.out.println("Congratulations! You completed the game in " + moves + " moves.");

        sc.close();                                                           
    }
}