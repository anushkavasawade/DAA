import java.util.Arrays;
import java.util.Comparator;

class Item {
    String name;
    double weight;
    double value;
    boolean divisible;

    Item(String name, double weight, double value, boolean divisible) {
        this.name = name;
        this.weight = weight;
        this.value = value;
        this.divisible = divisible;
    }
}

public class FractionalKnapsack {

    public static void main(String[] args) {
        double W = 50; 
        Item[] items = {
            new Item("Food", 20, 60, true),
            new Item("Medicine", 10, 100, false),
            new Item("Water", 30, 120, true),
            new Item("Medical Kit", 40, 200, false)
        };

        double totalValue = getMaxUtility(items, W);
        System.out.println("Maximum total utility value transported: " + totalValue);
    }

    public static double getMaxUtility(Item[] items, double W) {
        
        Arrays.sort(items, new Comparator<Item>() {
            public int compare(Item a, Item b) {
                double r1 = a.value / a.weight;
                double r2 = b.value / b.weight;
                return Double.compare(r2, r1);
            }
        });

        double totalValue = 0;
        double remainingWeight = W;

        for (Item item : items) {
            if (remainingWeight == 0)
                break;

            if (item.divisible) {
               
                if (item.weight <= remainingWeight) {
                    totalValue += item.value;
                    remainingWeight -= item.weight;
                    System.out.println("Taken full: " + item.name);
                } else {
                    double fraction = remainingWeight / item.weight;
                    totalValue += item.value * fraction;
                    remainingWeight = 0;
                    System.out.println("Taken fraction " + fraction + " of " + item.name);
                }
            } else {
                if (item.weight <= remainingWeight) {
                    totalValue += item.value;
                    remainingWeight -= item.weight;
                    System.out.println("Taken full (indivisible): " + item.name);
                }
            }
        }
        return totalValue;
    }
}
