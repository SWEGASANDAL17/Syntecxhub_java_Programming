import java.util.ArrayList;
import java.util.Scanner;

public class Bill {
    private ArrayList<Object> billItems;
    private double finalTotal;
    private Scanner scanner;
    
    public Bill() {
        billItems = new ArrayList<Object>();
        scanner = new Scanner(System.in);
    }
    
    public void displayMenu(String[] menuItems, double[] itemPrices) {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║         🍽️  MENU CARD 🍽️           ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║  No.   Item            Price       ║");
        System.out.println("╠════════════════════════════════════╣");
        
        for (int i = 0; i < menuItems.length; i++) {
            System.out.printf("║  %2d.   %-15s $%.2f      ║\n", 
                (i + 1), menuItems[i], itemPrices[i]);
        }
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Enter 0 to finish ordering\n");
    }
    
    public void takeOrderInteractively(String[] menuItems, double[] itemPrices) {
        while (true) {
            System.out.print("Select item number (1-" + menuItems.length + "): ");
            int choice = scanner.nextInt();
            
            if (choice == 0) {
                break;
            }
            
            if (choice < 1 || choice > menuItems.length) {
                System.out.println("❌ Invalid choice! Please try again.");
                continue;
            }
            
            System.out.print("Enter quantity: ");
            int quantity = scanner.nextInt();
            
            if (quantity <= 0) {
                System.out.println("❌ Invalid quantity!");
                continue;
            }
            
            String selectedItem = menuItems[choice - 1];
            double itemPrice = itemPrices[choice - 1];
            
            // Store order
            billItems.add(selectedItem);
            billItems.add(quantity);
            billItems.add(itemPrice);
            finalTotal += quantity * itemPrice;
            
            System.out.printf("✅ Added %d x %s = $%.2f\n", quantity, selectedItem, quantity * itemPrice);
        }
    }
    
    public void printBill() {
        System.out.println("\n╔════════════════════════════════════╗");
        System.out.println("║         🧾 FINAL BILL 🧾           ║");
        System.out.println("╠════════════════════════════════════╣");
        System.out.println("║ Item                  Qty   Amount ║");
        System.out.println("╠════════════════════════════════════╣");
        
        for (int i = 0; i < billItems.size(); i += 3) {
            String item = (String) billItems.get(i);
            int qty = (Integer) billItems.get(i + 1);
            double price = (Double) billItems.get(i + 2);
            double subtotal = qty * price;
            
            System.out.printf("║ %-20s %3d   $%-6.2f ║\n", item, qty, subtotal);
        }
        
        System.out.println("╠════════════════════════════════════╣");
        System.out.printf("║ TOTAL AMOUNT:               $%-6.2f ║\n", finalTotal);
        System.out.println("╚════════════════════════════════════╝");
    }
    
    public void closeScanner() {
        scanner.close();
    }
    
    public double getFinalTotal() {
        return finalTotal;
    }
}