public class LibraryPatron {
    private String fullName;
    private String department;
    private String dateOfBirth;
    private String phoneNumber;
    private int cardNumber;

    public LibraryPatron() {
        this.fullName = "N/A";
        this.department = "N/A";
        this.dateOfBirth = "N/A";
        this.phoneNumber = "N/A";
        this.cardNumber= 0;
    }

    public LibraryPatron(String fullName, String department, String dateOfBirth, String phoneNumber, int cardNumber) {
        this();
        this.fullName = fullName;
        this.department = department;
        this.dateOfBirth = dateOfBirth;
        this.phoneNumber = phoneNumber;
        this.cardNumber = cardNumber;
    }

    public String getFullName() {
        System.out.println(this.fullName);

        return this.fullName;
    }

    public String getDepartment() {
        System.out.println(this.department);

        return this.department;
    }

    public String getDateOfBirth() {
        System.out.println(this.dateOfBirth);

        return this.dateOfBirth;
    }

    public String getPhoneNumber() {
        System.out.println(this.phoneNumber);

        return this.dateOfBirth;
    }

    public int getCardNumber() {
        System.out.println(this.cardNumber);

        return this.cardNumber;
    }

    public void checkOut() {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked out a book. ");
    }

    public void checkOut(int quantity) {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked out books. Quantity: " + quantity);
    }

    public void checkOut(String... titles) {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked out books. Quantity: " + titles.length);

        for (String title : titles) {
            System.out.println("\"" + title + "\"");
        }
    }

    public void checkOut(Book... books) {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked out books. Quantity: " + books.length);

        for (Book book : books) {
            System.out.println("\"" + book.title + "\"");
        }
    }

    public void checkIn() {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked in a book. ");
    }

    public void checkIn(int quantity) {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked in books. Quantity: " + quantity);
    }

    public void checkIn(String... titles) {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked in books. Quantity: " + titles.length);

        for (String title : titles) {
            System.out.println("\"" + title + "\"");
        }
    }

    public void checkIn(Book... books) {
        System.out.println(this.fullName + " (" + this.cardNumber + ")" + " checked in books. Quantity: " + books.length);

        for (Book book : books) {
            System.out.println("\"" + book.title + "\"");
        }
    }
}
