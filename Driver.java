public class Driver {
    public static void main(String[] args) {
        // Menu items
        String[] dish = {"Sandwich", "Coffee", "French Fries", "Salad", "Burger", "Pizza", "Pasta"};
        double[] cost = {6.5, 3.2, 4.0, 3.5, 8.5, 10.0, 7.5};
        
        // Create bill
        Bill myBill = new Bill();
        
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║    WELCOME TO OUR RESTAURANT      ║");
        System.out.println("╚════════════════════════════════════╝");
        
        // Display menu and take order
        myBill.displayMenu(dish, cost);
        myBill.takeOrderInteractively(dish, cost);
        
        // Print final bill
        myBill.printBill();
        
        // Close scanner
        myBill.closeScanner();
        
        System.out.println("\nThank you! Visit again! 👋");
    }
}