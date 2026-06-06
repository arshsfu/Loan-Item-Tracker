// Name : Arshdeep Singh
// Student ID : 301560122
package cmpt213.assignment.loanitemstracker;

/**
 * Entry point of the loan items Tracker Application.
 * Creates the required objects, loads saved data, starts user interface, and saves data when program exits.
 */
public class Main {
    /**
     * Starts the loan Items Tracker Application 
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.loadFromFile();
        TextMenu menu = new TextMenu("Loan Items Tracker", manager);
        menu.start();
        manager.saveToFile();
    }
}
