class KnapsackBT {

    static int maxProfit = 0;

    static void knapsack(int[] profit, int[] weight,
                         int capacity, int index,
                         int currentWeight,
                         int currentProfit) {

        // Valid solution
        if (currentWeight <= capacity) {

            if (currentProfit > maxProfit)
                maxProfit = currentProfit;
        }

        // Stop condition
        if (index == profit.length)
            return;

        // Include item
        knapsack(profit, weight,
                capacity,
                index + 1,
                currentWeight + weight[index],
                currentProfit + profit[index]);

        // Exclude item
        knapsack(profit, weight,
                capacity,
                index + 1,
                currentWeight,
                currentProfit);
    }

    static void main(String[] args) {

        int[] profit = {60, 100, 120};
        int[] weight = {10, 20, 30};

        int capacity = 50;

        knapsack(profit, weight,
                capacity,
                0,
                0,
                0);

        System.out.println(
                "Maximum Profit = " + maxProfit);
    }
}
