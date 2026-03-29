import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Scanner;

public class dsq5 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        List<List<int[]>> hands = new ArrayList<>();
        for (int p = 0; p < 4; p++) {
            List<int[]> hand = new ArrayList<>();
            String[] tokens  = sc.nextLine().trim().split("\\s+");
            for (String tok : tokens) {
                String[] parts = tok.split(",");
                hand.add(new int[]{Integer.parseInt(parts[0]), Integer.parseInt(parts[1])});
            }
            hands.add(hand);
        }
        int firstPlayer = sc.nextInt() - 1;
        sc.close();

        Deque<int[]> stack         = new ArrayDeque<>();
        int currentPlayer          = firstPlayer;
        int lastPlayerWhoMoved     = -1;
        int consecutivePasses      = 0;
        int winner                 = -1;

        outer:
        while (true) {
            List<int[]> hand = hands.get(currentPlayer);

            boolean mustPlay = stack.isEmpty()
                || (consecutivePasses >= 3 && currentPlayer == lastPlayerWhoMoved);

            int[] cardToPlay = null;

            if (mustPlay) {
                cardToPlay = smallestCard(hand);
            } else {
                int[] top   = stack.peek();
                int reqCat  = top[1];
                int minVal  = top[0];
                cardToPlay  = bestPlayable(hand, reqCat, minVal);
            }

            if (cardToPlay != null) {
                stack.push(cardToPlay);
                hand.remove(cardToPlay);  
                lastPlayerWhoMoved = currentPlayer;
                consecutivePasses  = 0;

                if (hand.isEmpty()) {
                    winner = currentPlayer + 1;
                    break outer;
                }
            } else {
                consecutivePasses++;
            }

            currentPlayer = (currentPlayer + 1) % 4;

        }

        System.out.println(winner);
        while (!stack.isEmpty()) {
            int[] card = stack.pop();
            System.out.println(card[0] + "," + card[1]);
        }
    }

    /**
     */
    static int[] smallestCard(List<int[]> hand) {
        int[] best = null;
        for (int[] card : hand) {
            if (best == null
                    || card[1] < best[1]
                    || (card[1] == best[1] && card[0] < best[0])) {
                best = card;
            }
        }
        return best;
    }

    static int[] bestPlayable(List<int[]> hand, int reqCat, int minVal) {
        int[] best = null;
        for (int[] card : hand) {
            if (card[1] == reqCat && card[0] > minVal) {
                if (best == null || card[0] < best[0]) {
                    best = card;
                }
            }
        }
        return best;
    }
}


