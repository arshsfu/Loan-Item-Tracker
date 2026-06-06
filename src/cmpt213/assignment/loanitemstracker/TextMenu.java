// Name : Arshdeep Singh
// Student ID : 301560122

package cmpt213.assignment.loanitemstracker;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
/**
 * Provides the text based user interface for the Loan Items Tracker Application,
 * Displays menus, accepts user input, and performs actions on loan items.
 * 
 */
public class TextMenu {
    private String title;
    private Scanner scanner;    
    private Manager manager;
    /**
     * Constructs a TextMenu with the specified title and manager.
     * @param title the menu title
     * @param manager the loan item manager
     */
    public TextMenu(String title,Manager manager) {
        this.title = title;
        this.manager = manager;
        scanner = new Scanner(System.in);
    }
    /**
     * Displays the main menu and available options
     */
    public void displayMenu(){
        printBorder();
        System.out.println("Today is: " + LocalDate.now());
        System.out.println("1: List all items");
        System.out.println("2: Add an item");
        System.out.println("3: Remove an item");
        System.out.println("4: List overdue items");
        System.out.println("5: List upcoming items");
        System.out.println("6: Exit");

    }
    /**
     * Prints a decorative border around the menu title.
     */
    private void printBorder(){
        int borderLength = title.length() + 4;
        System.out.println("#".repeat(borderLength));
        System.out.println("# " + title + " #");
        System.out.println("#".repeat(borderLength));
    }
    /**
     * Prompts the user to select a menu option.
     * @return the selected menu option
     */ 
    public int getMenuChoice(){
        int choice;
        while(true){
            System.out.print("Choose an option by entering (1-6): ");
            choice = scanner.nextInt();
            if(choice >= 1 && choice <= 6) {
                return choice;
            } else {
                System.out.println("Invalid selection. Enter a number between 1 and 6.");

            }
        }
    }
    /**
     * Starts the main application loop and processes user menu selections until user exits.
     */ 
    public void start() {
        boolean running = true;
        while (running) {

            displayMenu();
            int choice = getMenuChoice();
            switch (choice) {
                case 1:
                    listAllItems();
                    break;
                case 2:
                    addItem();
                    break;
                case 3:
                    removeItem();
                    break;
                case 4:
                    listOverdueItems();
                    break;
                case 5:
                    listUpcomingItems();
                    break;
                case 6:
                    System.out.println("Saving the list to ./list.json... ");
                    System.out.println("Thanks for using the Loan Items Tracker!");
                    running = false;
                    break;
            }
            System.out.println();
        }
    }
    /**
     * Displays all loan items currently stored.
     */
    private void listAllItems(){
        if(manager.getSize() == 0){
            System.out.println("No items to display.");
            return;
        }
        int counter = 1;
        for(LoanItem item : manager.getAllItems()){
            System.out.println("#" +counter + ": ");
            System.out.println(item);
            counter++;
        }
    }
    /**
     * Prompts the user for loan item information and adds a new loan item to the collection.
     */
    private void addItem() {
        System.out.print("Enter the name of the loan item: ");
        scanner.nextLine(); 
        String name = scanner.nextLine();
        int year;
        while (true) {
            System.out.print("Enter the year of the due date (e.g., 2026): ");
            year = scanner.nextInt();
            if (year >= 1900) {
                break;
            }
            System.out.println("Error: year must be at least 1900.");
        }
        int month;
        while (true) {
            System.out.print("Enter the month of the due date (1-12): ");
            month = scanner.nextInt();
            if (month >= 1 && month <= 12) {
                break;
            }
            System.out.println("Error: month must be between 1 and 12.");
        }
        LocalDate dueDate;
        while (true) {
            System.out.print("Enter the day of the due date (1-28/29/30/31): ");
            int day = scanner.nextInt();
            try {
                dueDate = LocalDate.of(year,month,day);
                break;
            } catch (Exception e) {

                System.out.println("Error: this date does not exist.");
            }
        }
        scanner.nextLine();
        System.out.print("Enter the publisher of the loan item: ");
        String publisher = scanner.nextLine();
        System.out.print("Enter the name to which the item is loaned: ");
        String loanedTo = scanner.nextLine();
        LoanItem item = new LoanItem(name,dueDate,publisher,loanedTo);
        manager.addItem(item);
        System.out.println(name + " has been added to the list.");
    }

    /**
     * Displays all loan items with their corresponding numbers, prompts the user to select an item to remove, and removes the selected item from the collection.
     */
    private void removeItem(){
        if(manager.getSize() == 0){
            System.out.println("No items to show.");
            return;
        }
        int counter = 1;
        for(LoanItem item : manager.getAllItems()){
            System.out.println("#" + counter);
            System.out.println(item);
            System.out.println();
            counter++;
        }
        int selection;
        while(true){
            System.out.print("Enter the item number you want to remove (0 to cancel): ");
            selection = scanner.nextInt();
            if(selection == 0){
                return;
            }
            if(selection >=1 && selection <=manager.getSize()){
                break;
            }
            System.out.println("Invalid selection. Enter a number between 0 and " + manager.getSize());
        }
        LoanItem removedItem = manager.removeItem(selection - 1);
        System.out.println(removedItem.getName() + " has been removed from the list.");
    }

    /**
     * Displays all overdue loan items, which are items with due dates before the current date.
     */
    private void listOverdueItems(){
        List<LoanItem> overdueItems = manager.getOverdueItems();
        if(overdueItems.isEmpty()){
            System.out.println("No items to show.");
            return;
        }

        java.util.concurrent.atomic.AtomicInteger counter = new java.util.concurrent.atomic.AtomicInteger(1);
        overdueItems.forEach(item -> {
            System.out.println("#" + counter.getAndIncrement());
            System.out.println(item);
            System.out.println();
        });
    }
    
    /**
     * Displays all upcoming loan items, which are items with due dates on or after the current date.
     * Items due today are included in this list.
     */
    private void listUpcomingItems(){
        List<LoanItem> upcomingItems = manager.getUpcomingItems();
        if(upcomingItems.isEmpty()){
            System.out.println("No items to show.");
            return;
        }
        java.util.concurrent.atomic.AtomicInteger counter = new java.util.concurrent.atomic.AtomicInteger(1);
        upcomingItems.forEach(item -> {
            System.out.println("#" + counter.getAndIncrement());
            System.out.println(item);
            System.out.println();
        });
    }
}
