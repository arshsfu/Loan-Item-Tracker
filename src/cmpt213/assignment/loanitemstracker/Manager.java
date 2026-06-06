// Name : Arshdeep Singh
// Student ID : 301560122

package cmpt213.assignment.loanitemstracker;

import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.time.LocalDate;
import java.util.stream.Collectors;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;

/**
 * Manages the collection of loan items.
 * Provides functionality for adding, removing,sorting, loading, saving, and filtering loan items.
 */
public class Manager {
    private static final String FILE_NAME = "./list.json";
    private ArrayList<LoanItem> loanItems;

    /**
     * Constructs an empty Manager
     * 
     */ 
    public Manager() {
        this.loanItems = new ArrayList<>();
    }
    /**
     * Adds a loan item to the collection and keeps the collection sorted by due date.
     *
     * @param item the loan item to add
     */
    public void addItem(LoanItem item) {
        loanItems.add(item);
        sortItems();
    }
    /**
     * Removes a loan item at the specified index.
     *
     * @param index the index of the item to remove
     * @return the removed loan item
     */
    public LoanItem removeItem(int index) {
        return loanItems.remove(index);
    }
    /**
     * Return all loan items currently stored
     * 
     * @return list of loan items
     */
    public ArrayList<LoanItem> getAllItems() {
        return loanItems;
    }
    /**
     * Returns the number of loan items currently stored.
     * @return the number of loan items
     */
    public int getSize() {
        return loanItems.size();
    }
    /**
     * Returns all overdue loan items.
     * Uses Stream API to filter items due before today.
     * 
     * @return list of overdue loan items
     */
    public List<LoanItem> getOverdueItems(){
        return loanItems.stream().filter(item -> item.getDueDate().isBefore(LocalDate.now())).collect(Collectors.toList());
    }
    /**
     * Returns all upcoming loan items.
     * Includes items due today and in the future.
     * 
     * @return list of upcoming loan items
     */
    public List<LoanItem> getUpcomingItems(){
        return loanItems.stream().filter(item -> !item.getDueDate().isBefore(LocalDate.now())).collect(Collectors.toList());
    }
    /**
     * Sorts all loan items by due date from oldest to newest.
     * Uses Comparator to compare due dates.
     */
    private void sortItems(){
        loanItems.sort(Comparator.comparing(LoanItem::getDueDate));
    }
    /**
     * Saves all loan items to the JSON file specified by FILE_NAME.
     */
    public void saveToFile(){
        Gson gson = createGson();

        try(FileWriter writer = new FileWriter(FILE_NAME)){
            gson.toJson(loanItems, writer);
        } catch (IOException e) {
            System.out.println("Error saving File: " + e.getMessage());
        }
    }
    /**
     * Loads loan items from the JSON file.
     * If the file does not exist, an empty list is used.
     */
    public void loadFromFile(){
        Gson gson = createGson();

        try(FileReader reader = new FileReader(FILE_NAME)){
            Type listType = new TypeToken<ArrayList<LoanItem>>(){}.getType();
            ArrayList<LoanItem> loadedItems = gson.fromJson(reader, listType);
            if (loadedItems != null) {
                loanItems = loadedItems;
            }
            sortItems();
        } catch (IOException e) {
            // First time running the program, file may not exist.
        }
    }
    /**
     * Creates a Gson object configured to properly read and write LocalDate objects in JSON.
     * 
     * @return configured Gson instance
     */
    private Gson createGson(){
        return new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new TypeAdapter<LocalDate>() {
                /**
                 * Writes a LocalDate value as JSON
                 * 
                 * @param jsonWriter JSON writer
                 * @param localDate LocalDate value
                 * @throws IOException if writing fails
                 */
                @Override
                public void write(JsonWriter jsonWriter, LocalDate localDate) throws IOException {
                    jsonWriter.value(localDate.toString());
                }
                /**
                 * Reads a LocalDate value from JSON
                 * 
                 * @param jsonReader JSON reader
                 * @return parsed LocalDate 
                 * @throws IOException if reading fails
                 */
                @Override
                public LocalDate read(JsonReader jsonReader) throws IOException {
                    return LocalDate.parse(jsonReader.nextString());
                }
            })
            .setPrettyPrinting()
            .create();
    }
}
