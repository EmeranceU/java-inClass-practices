public class ServiceUsageTracker {

    static double totalUnits = 50;
    static double usedUnits = 0;

    public static void main(String[] args) {

        int choice = 1;
        double amount = 30;

        do {
            System.out.println("1. Consume service units");
            System.out.println("2. Check remaining units");
            System.out.println("3. View usage percentage");
            System.out.println("4. Reset usage");
            System.out.println("0. Exit");

            switch (choice) {
                case 1:
                    consumeUnits(amount);
                    break;
                case 2:
                    checkRemainingUnits();
                    break;
                case 3:
                    calculateUsagePercentage();
                    break;
                case 4:
                    usedUnits = 0;
                    System.out.println("Usage has been reset.");
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }

            choice--;

        } while (choice != 0);
    }

    public static void consumeUnits(double units) {
        if (units < 0) {
            System.out.println("Error: negative units not allowed.");
            return;
        }
        double remaining = totalUnits - usedUnits;
        if (units > remaining) {
            System.out.println("Error: not enough units remaining.");
            return;
        }
        usedUnits += units;
        System.out.println("Units consumed: " + units);
        System.out.println("Remaining: " + (totalUnits - usedUnits));
    }

    public static void checkRemainingUnits() {
        double remaining = totalUnits - usedUnits;
        System.out.println("Total units: " + totalUnits);
        System.out.println("Used units: " + usedUnits);
        System.out.println("Remaining units: " + remaining);
    }

    public static void calculateUsagePercentage() {
        if (totalUnits == 0) {
            System.out.println("Error: total units is zero.");
            return;
        }
        double percentage = (usedUnits / totalUnits) * 100;
        System.out.println("Usage percentage: " + percentage + "%");
    }
}