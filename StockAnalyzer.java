import java.util.*;

class StockAnalyzer {
    // Stack stores pairs of (price, span)
    private Stack<int[]> stack;

    public StockAnalyzer() {
        stack = new Stack<>();
    }

    public int next(int price) {
        int span = 1; // span of current price

        // While stack top price is less than or equal to current price, pop and add its span
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1];
        }

        // Push current price and its span to the stack
        stack.push(new int[]{price, span});

        return span;
    }

    public static void main(String[] args) {
        StockAnalyzer analyzer = new StockAnalyzer();
        int[] prices = {100, 80, 60, 70, 60, 75, 85};

        System.out.println("Stock spans:");
        for (int price : prices) {
            System.out.println(analyzer.next(price));
        }
    }
}