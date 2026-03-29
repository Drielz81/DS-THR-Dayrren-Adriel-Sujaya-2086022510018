import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class dsq4 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (!line.isEmpty()) {
                if (sb.length() > 0) sb.append(" ");
                sb.append(line);
            }
        }
        sc.close();

        String[] cards = sb.toString().split("\\s+");

        List<List<String>> stacks    = new ArrayList<>();
        List<Set<String>>  stackSets = new ArrayList<>();

        for (String card : cards) {
            if (card.isEmpty()) continue;

            boolean placed = false;
            for (int i = 0; i < stacks.size(); i++) {
                if (!stackSets.get(i).contains(card)) {
                    stacks.get(i).add(card);
                    stackSets.get(i).add(card);
                    placed = true;
                    break;
                }
            }

            if (!placed) {
                List<String> newList = new ArrayList<>();
                Set<String>  newSet  = new HashSet<>();
                newList.add(card);
                newSet.add(card);
                stacks.add(newList);
                stackSets.add(newSet);
            }
        }

        for (List<String> stack : stacks) {
            System.out.println(String.join(" ", stack));
        }
    }
}
    

