// Name : Arshdeep Singh
// Student ID : 301560122

package cmpt213.assignment.loanitemstracker;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/**
 * Represents a loan item tracked by the application.
 * Stores the item's name, due date, publisher,
 * and the person to whom it is loaned.
 */
public class LoanItem{
    private String name;
    private LocalDate dueDate;
    private String publisher;
    private String loanedTo;
    /**
     * Constructs a loan item with the specified information.
     *
     * @param name the name of the loan item
     * @param dueDate the due date of the loan item
     * @param publisher the publisher of the loan item
     * @param loanedTo the person to whom the item is loaned
     */
    LoanItem(String name, LocalDate dueDate, String publisher, String loanedTo){
        this.name = name;
        this.dueDate = dueDate;
        this.publisher = publisher;
        this.loanedTo = loanedTo;
    }
    /**
     * Returns the name of the loan item.
     *
     * @return the item name
     */
    public String getName() {
        return name;
    }
    /**
     * Returns the due date of the loan item.
     *
     * @return the due date
     */
    public LocalDate getDueDate() {
        return dueDate;
    }
    
    /**
     * Returns the publisher of the loan item.
     *
     * @return the publisher name
     */
    public String getPublisher() {
        return publisher;
    }
    /**
     * Returns the name of the person to whom the item is loaned.
     *
     * @return the borrower's name
     */
    public String getLoanedTo() {
        return loanedTo;
    }
    /**
     * Returns the current due status of the loan item.
     * Indicates whether the item is overdue,due today, or due in a future number of days.
     *
     * @return a string describing the due status
     */
    public String getDueStatus(){
        long daysDiff = ChronoUnit.DAYS.between(LocalDate.now(), dueDate);
        if(daysDiff > 0){
            return "Due in " + daysDiff + " day(s)";
        }
        if(daysDiff == 0){
            return "Due today";
        } 

        return "Overdue by " + Math.abs(daysDiff) + " day(s)";
    }
    /**
     * Returns a formatted string representation of the loan item.
     * 
     * @return formatted loan item information
     */
    @Override
    public String toString(){
        return name + "\n -published by " + publisher + "\n -loaned to " + loanedTo + "\n -due on " + dueDate + " (" + getDueStatus() + ")";

    }
}