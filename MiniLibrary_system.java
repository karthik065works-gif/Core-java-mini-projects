package MiniProjects;

class Book {
    private static int nextId = 1001;
    private static int totalBooksIssued = 0;
    private static final int ALLOWED_DAYS = 14;
    private static final int LATE_FEE_PER_DAY = 5;

    private final int id;
    private final String title;
    private final String author;
    private boolean isIssued;
    private String borrowerName;

    public Book(String title, String author) {
        this.id = nextId++;
        this.title = title;
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public static int getTotalBooksIssued() {
        return totalBooksIssued;
    }

    public void issueBook(String memberName) {
        if (!isIssued) {
            this.isIssued = true;
            this.borrowerName = memberName;
            totalBooksIssued++;

            System.out.println("Book issued to: " + memberName);
            System.out.println("Return within: " + ALLOWED_DAYS + " days");
            System.out.println("Issue details: " + this);
        } else {
            System.out.println("Book is currently with: " + borrowerName);
            System.out.println("Look for some other book.");
        }
    }

    public void returnBook(int daysKept) {
        if (!this.isIssued) {
            System.out.println("Book is not currently issued.");
            return;
        }

        if (daysKept <= ALLOWED_DAYS) {
            System.out.println("Returned before deadline, no fine.");
        } else {
            int totalExcess = daysKept - ALLOWED_DAYS;
            int amtPayable = totalExcess * LATE_FEE_PER_DAY;
            System.out.println("Late fee liable for " + borrowerName + ": ₹" + amtPayable);
        }

        System.out.println("Book returned by: " + borrowerName);
        this.isIssued = false;
        this.borrowerName = null;
        totalBooksIssued--;
        System.out.println("Book available for issue.");
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", isIssued=" + isIssued +
                ", borrowerName='" + borrowerName + '\'' +
                '}';
    }
}

public class BookLending {
    public static void main(String[] args) {
        Book b1 = new Book("Noddy", "Enid Blyton");
        b1.issueBook("Karthik S");
        b1.returnBook(12);
        b1.issueBook("Dishant");
    }
}
