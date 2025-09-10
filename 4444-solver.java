import java.util.*;

public class FourFoursSolver {

    static class Expr {
        double value;
        String expr;
        Expr(double v, String e) {
            value = v;
            expr = e;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int target = scanner.nextInt();
        String solution = solve(target);

        if (solution == null) {
            System.out.println("No solution found for " + target);
        } else {
            System.out.println("Solution for " + target + ": " + solution + " = " + target);
        }
    }

    public static String solve(int target) {
        List<Double> nums = Arrays.asList(4.0, 4.0, 4.0, 4.0);
        List<String> exprs = Arrays.asList("4", "4", "4", "4");
        return search(nums, exprs, target);
    }

    private static String search(List<Double> nums, List<String> exprs, int target) {
        if (nums.size() == 1) {
            double val = nums.get(0);
            if (Math.abs(val - target) < 1e-6) {
                return exprs.get(0); // first valid solution found
            }
            return null;
        }

        for (int i = 0; i < nums.size(); i++) {
            for (int j = i + 1; j < nums.size(); j++) {
                double a = nums.get(i), b = nums.get(j);
                String ea = exprs.get(i), eb = exprs.get(j);

                List<Double> resultsVals = new ArrayList<>();
                List<String> resultsExprs = new ArrayList<>();

                // Try operations
                resultsVals.add(a + b);
                resultsExprs.add("(" + ea + " + " + eb + ")");

                resultsVals.add(a - b);
                resultsExprs.add("(" + ea + " - " + eb + ")");

                resultsVals.add(b - a);
                resultsExprs.add("(" + eb + " - " + ea + ")");

                resultsVals.add(a * b);
                resultsExprs.add("(" + ea + " * " + eb + ")");

                if (Math.abs(b) > 1e-6) {
                    resultsVals.add(a / b);
                    resultsExprs.add("(" + ea + " / " + eb + ")");
                }
                if (Math.abs(a) > 1e-6) {
                    resultsVals.add(b / a);
                    resultsExprs.add("(" + eb + " / " + ea + ")");
                }

                // Recurse
                for (int k = 0; k < resultsVals.size(); k++) {
                    List<Double> nextNums = new ArrayList<>();
                    List<String> nextExprs = new ArrayList<>();
                    for (int m = 0; m < nums.size(); m++) {
                        if (m != i && m != j) {
                            nextNums.add(nums.get(m));
                            nextExprs.add(exprs.get(m));
                        }
                    }
                    nextNums.add(resultsVals.get(k));
                    nextExprs.add(resultsExprs.get(k));

                    String found = search(nextNums, nextExprs, target);
                    if (found != null) {
                        return found; // stop at first valid solution
                    }
                }
            }
        }
        return null;
    }
}
