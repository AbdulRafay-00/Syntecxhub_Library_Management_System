import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Library {

    private Map<String, BooksDetail> BooksDetails = new HashMap<>();

    public Library() {
        loadFromFile();
    }

// Load file into Map at startup
    private void loadFromFile() {
        File file = new File("LibraryStorage.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {

            String line;
            while ((line = reader.readLine()) != null) {

                String[] parts = line.split(",");

                if (parts.length == 4) {
                    BooksDetail BooksDetail = new BooksDetail(
                            parts[0],
                            parts[1],
                            parts[2],
                            parts[3]
                    );

                    BooksDetails.put(BooksDetail.getBookId(), BooksDetail);
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading file.");
        }
    }

// Add BooksDetail
    public void addBooksDetail(BooksDetail BooksDetail) {

        if (BooksDetails.containsKey(BooksDetail.getBookId())) {
            System.out.println("BooksDetail ID already exists.");
            return;
        }

        BooksDetails.put(BooksDetail.getBookId(), BooksDetail);
        saveToFile();
        System.out.println("BooksDetail added successfully.");
    }

// Search BooksDetail (O(1))
    public void searchBooksDetail(String BooksDetailId) {

        BooksDetail BooksDetail = BooksDetails.get(BooksDetailId);

        if (BooksDetail == null) {
            System.out.println("BooksDetail not found.");
        } else {
            System.out.println(BooksDetail);
        }
    }

// Remove BooksDetail
    public void removeBooksDetail(String BooksDetailId) {

        if (BooksDetails.remove(BooksDetailId) != null) {
            saveToFile();
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("Book not found.");
        }
    }

// Save Map to file after each add/remove
    private void saveToFile() {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("LibraryStorage.txt"))) {

            for (BooksDetail BooksDetail : BooksDetails.values()) {

                String line = BooksDetail.getBookId() + "," +
                        BooksDetail.getBookName() + "," +
                        BooksDetail.getAuthorName() + "," +
                        BooksDetail.getPublisherName();

                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }
}