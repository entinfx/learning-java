public class App {
    static void main() {
        /* Flower shop */
        Flower[] bouquet1 = {
                new Rose("Netherlands", 3, 14.99),
                new Tulip("France", 4, 11.99),
                new Daisy("Poland", 4, 10.99)
        };

        Flower[] bouquet2 = {
                new Rose("Netherlands", 3, 14.99),
                new Daisy("Australia", 3, 16.99),
                new Daisy("Australia", 3, 16.99)
        };

        Flower[] bouquet3 = {
                new Tulip("Portugal", 3, 15.99),
                new Orchid("France", 4, 11.99),
                new Daisy("Poland", 4, 10.99)
        };

        // Cost of bouquet 1
        double totalCost = 0.0;

        for (Flower flower : bouquet1) {
            totalCost += flower.price;
        }

        System.out.println("Cost of bouquet 1: " + totalCost);

        // Cost of bouquet 2
        totalCost = 0.0;

        for (Flower flower : bouquet2) {
            totalCost += flower.price;
        }

        System.out.println("Cost of bouquet 2: " + totalCost);

        // Cost of bouquet 3
        totalCost = 0.0;

        for (Flower flower : bouquet3) {
            totalCost += flower.price;
        }

        System.out.println("Cost of bouquet 3: " + totalCost);

        // Total number of flowers created:
        System.out.println("Total number of flowers sold: " + Flower.count);
    }
}
