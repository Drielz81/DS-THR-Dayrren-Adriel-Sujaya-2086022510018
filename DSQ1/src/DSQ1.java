import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class DSQ1 {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int T = scanner.nextInt();
        int[] times = new int[n];
        for (int i = 0; i < n; i++) times[i] = scanner.nextInt();
        scanner.close();

        Integer[] idx = new Integer[n];
        for (int i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, (a, b) -> times[a] - times[b]);

        int[] t     = new int[n];
        int[] label = new int[n];
        for (int i = 0; i < n; i++) {
            t[i]     = times[idx[i]];
            label[i] = idx[i] + 1;
        }

        List<String>  steps        = new ArrayList<>();
        List<Integer> nonSurvivors = new ArrayList<>();
        int elapsed = 0;
        int lo = 0, hi = n - 1;

        while (lo <= hi) {
            int remaining = hi - lo + 1;

            if (remaining == 1) {
                if (elapsed + t[lo] <= T) {
                    steps.add(label[lo] + " ->");
                    elapsed += t[lo];
                } else {
                    nonSurvivors.add(label[lo]);
                }
                lo++;

            } else if (remaining == 2) {
                if (elapsed + t[hi] <= T) {
                    steps.add(label[lo] + " " + label[hi] + " ->");
                    elapsed += t[hi];
                } else if (elapsed + t[lo] <= T) {
                    steps.add(label[lo] + " ->");
                    elapsed += t[lo];
                    nonSurvivors.add(label[hi]);
                } else {
                    nonSurvivors.add(label[lo]);
                    nonSurvivors.add(label[hi]);
                }
                lo = hi + 1;

            } else if (remaining == 3) {
                int cost = t[hi] + t[lo] + t[lo + 1];
                if (elapsed + cost <= T) {
                    steps.add(label[lo] + " " + label[hi] + " ->");
                    elapsed += t[hi];
                    steps.add(label[lo] + " <-");
                    elapsed += t[lo];
                    steps.add(label[lo] + " " + label[lo + 1] + " ->");
                    elapsed += t[lo + 1];
                } else {
                    // partial saves
                    if (elapsed + t[hi] + t[lo] + t[lo + 1] > T) {
                        // try 2 fastest only
                        if (elapsed + t[lo + 1] <= T) {
                            steps.add(label[lo] + " " + label[lo + 1] + " ->");
                            elapsed += t[lo + 1];
                            nonSurvivors.add(label[hi]);
                        } else if (elapsed + t[lo] <= T) {
                            steps.add(label[lo] + " ->");
                            elapsed += t[lo];
                            nonSurvivors.add(label[lo + 1]);
                            nonSurvivors.add(label[hi]);
                        } else {
                            for (int i = lo; i <= hi; i++) nonSurvivors.add(label[i]);
                        }
                    }
                }
                lo = hi + 1;

            } else {
                int costA = t[lo] + t[hi] + t[lo] + t[hi - 1];   
                int costB = t[lo + 1] + t[lo] + t[hi] + t[lo + 1]; 

                if (costA <= costB) {
                    // Strategy A
                    steps.add(label[lo] + " " + label[hi] + " ->");
                    elapsed += t[hi];
                    steps.add(label[lo] + " <-");
                    elapsed += t[lo];
                    steps.add(label[lo] + " " + label[hi - 1] + " ->");
                    elapsed += t[hi - 1];
                    hi -= 2;
                    if (lo <= hi) {
                        steps.add(label[lo] + " <-");
                        elapsed += t[lo];
                    }
                } else {
                    // Strategy B
                    steps.add(label[lo] + " " + label[lo + 1] + " ->");
                    elapsed += t[lo + 1];
                    steps.add(label[lo] + " <-");
                    elapsed += t[lo];
                    steps.add(label[hi - 1] + " " + label[hi] + " ->");
                    elapsed += t[hi];
                    hi -= 2;
                    if (lo <= hi) {
                        steps.add(label[lo + 1] + " <-");
                        elapsed += t[lo + 1];
                    }
                }

                if (elapsed > T) {
                    for (int i = lo; i <= hi; i++) nonSurvivors.add(label[i]);
                    lo = hi + 1;
                }
            }
        }

        for (String s : steps) System.out.println(s);

        if (!nonSurvivors.isEmpty()) {
            StringBuilder sb = new StringBuilder("Non-survivors: [");
            for (int i = 0; i < nonSurvivors.size(); i++) {
                if (i > 0) sb.append(",");
                sb.append(nonSurvivors.get(i));
            }
            sb.append("]");
            System.out.println(sb);
        }
    }
}

