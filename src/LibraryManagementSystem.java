import java.time.LocalDate;
import java.util.ArrayList;
import java.time.temporal.ChronoUnit;

public class LibraryManagementSystem {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Comprehensive OOP Project
         *
         * Instruksi: Implementasikan sistem manajemen perpustakaan lengkap
         * yang menerapkan semua konsep OOP yang telah dipelajari.
         */

        // ===== SETUP LIBRARY SYSTEM =====
        System.out.println("=== LIBRARY MANAGEMENT SYSTEM ===");

        // Latihan 1: Setup library dengan berbagai tipe buku dan member
        // Buat library instance
        Library library = new Library("Perpustakaan UNAI", 3, 14);
        // Tambahkan berbagai buku
        Book book1 = new Book("978-602-407-781-5", "\n" + "Dongeng Lengkap Kancil", "Kak Thifa", "Laksana", 2020, BookCategory.FICTION);
        Book book2 = new Book("978-602-407-423-4", "Bukan Cinta Monyet", " Purnama Teduh", "Laksana", 2018, BookCategory.FICTION);
        Book book3 = new Book("978-602-5783-82-1", "Kamis yang Manis", "John Steinbeck", "Basabasi", 2019, BookCategory.FICTION);
        Book book4 = new Book("978-623-92430-9-8", "Romeo Juliet", "William Shakespeare", "Buku Bijak", 2020, BookCategory.FICTION);
        Book book5 = new Book("978-602-5783-38-8", "Air Mata Manggar", "Arif Hidayat", "Basabasi", 2018, BookCategory.FICTION);

        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);
        library.addBook(book4);
        library.addBook(book5);

        // Daftarkan beberapa member
        Member member1 = new Member("M001", "Ayrton Senna", "Senna@gmail.com", "081234567890", "Jakarta", MembershipType.STUDENT);
        Member member2 = new Member("M002", "Michael Schumacher", "Schumacher@gmail.com", "081234567891", "Bandung", MembershipType.FACULTY);
        Member member3 = new Member("M003", "Niki Lauda", "Lauda@gmail.com", "081234567892", "Surabaya", MembershipType.PUBLIC);

        library.registerMember(member1);
        library.registerMember(member2);
        library.registerMember(member3);

        System.out.println("Library setup selesai!");
        System.out.println("Total buku: " + Book.totalBooks);
        System.out.println("Total member: " + Member.totalMembers);

        // ===== BOOK OPERATIONS =====
        System.out.println("\\n=== BOOK OPERATIONS ===");

        // Latihan 2: Operasi buku
        // Tambah buku baru
        Book newBook = new Book("978-0-596-52068-7", "JavaScript: The Good Parts", "Douglas Crockford", "O'Reilly", 2008, BookCategory.SCIENCE);
        library.addBook(newBook);
        System.out.println("Buku baru ditambahkan!");
        // Cari buku berdasarkan kriteria
        System.out.println("\nMencari buku dengan kata kunci 'Clean':");
        ArrayList<Book> searchResults = library.searchBooks("Clean");
        for (Book book : searchResults) {
            book.displayBookInfo();
        }
        // Update informasi buku
        System.out.println("\nUpdate informasi buku:");
        book1.setBorrowCount(5);
        System.out.println("Borrow count untuk 'Clean Code' diupdate menjadi: " + book1.getBorrowCount());

        // ===== MEMBER OPERATIONS =====
        System.out.println("\\n=== MEMBER OPERATIONS ===");

        // Latihan 3: Operasi member
        // Registrasi member baru
        Member newMember = new Member("M004", "Jos Verstappen", "Verstappen@gmail.com",
                "081234567893", "Yogyakarta", MembershipType.STUDENT);
        library.registerMember(newMember);
        System.out.println("Member baru terdaftar: " + newMember.getName());
        // Update informasi member
        member1.setPhone("081999999999");
        System.out.println("Phone number " + member1.getName() + " diupdate");
        // Cek status member
        System.out.println("\nStatus member:");
        System.out.println(member1.getName() + " - Active: " + member1.isActive());
        System.out.println(member1.getName() + " - Dapat pinjam lagi? " + member1.canBorrowMore(2));
        System.out.println("Durasi keanggotaan: " + member1.calculateMembershipDuration() + " hari");

        // ===== BORROWING SYSTEM =====
        System.out.println("\\n=== BORROWING SYSTEM ===");

        // Latihan 4: Sistem peminjaman
        // Pinjam buku
        System.out.println("\nProses peminjaman:");
        boolean borrow1 = library.borrowBook(member1.getMemberId(), book1.getIsbn());
        boolean borrow2 = library.borrowBook(member1.getMemberId(), book2.getIsbn());
        boolean borrow3 = library.borrowBook(member2.getMemberId(), book3.getIsbn());
        // Kembalikan buku
        System.out.println("\nProses pengembalian:");
        boolean return1 = library.returnBook(member1.getMemberId(), book1.getIsbn());
        // Cek denda
        System.out.println("\nSimulasi pengecekan denda:");
        BorrowRecord overdueRecord = new BorrowRecord("R999", member3.getMemberId(),
                book4.getIsbn(),
                LocalDate.now().minusDays(20), 14);
        System.out.println("Buku dipinjam 20 hari yang lalu (overdue 6 hari)");
        System.out.println("Overdue? " + overdueRecord.isOverdue());
        System.out.println("Denda: Rp " + overdueRecord.calculateFine());
        // Perpanjang peminjaman
        System.out.println("\nMemperpanjang peminjaman:");
        boolean extended = overdueRecord.extendLoan(7);
        if (extended) {
            System.out.println("Peminjaman diperpanjang 7 hari");
        }

        // ===== REPORTING =====
        System.out.println("\\n=== REPORTING ===");

        // Latihan 5: Sistem reporting
        // Laporan buku terpopuler
        System.out.println("=== Popular Books Report ===");
        library.generatePopularBooksReport();
        // Laporan member aktif
        System.out.println("\n=== Active Members Report ===");
        library.generateActiveMembersReport();
        // Laporan denda
        System.out.println("\n=== Overdue Report ===");
        library.generateOverdueReport();
        // Statistik perpustakaan
        System.out.println("\n=== Library Statistics ===");
        library.displayLibraryStats();

        // ===== ADMIN FUNCTIONS =====
        System.out.println("\\n=== ADMIN FUNCTIONS ===");

        // Latihan 6: Fungsi admin
        // Backup data
        library.backup();
        // Generate reports
        // System maintenance
        library.maintenance();

        System.out.println("\n=== Library Utils Demo ===");
        System.out.println("ISBN valid? " + LibraryUtils.isValidISBN("978-0-13-468599-1"));
        System.out.println("Email valid? " + LibraryUtils.isValidEmail("test@gmail.com"));
        System.out.println("Formatted date: " + LibraryUtils.formatDate(LocalDate.now()));
        System.out.println("Late fee (5 hari): Rp " + LibraryUtils.calculateLateFee(5));
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class Book dengan encapsulation lengkap
class Book {
    // Private instance variables
    // isbn, title, author, publisher, yearPublished, category, isAvailable, borrowCount
    private String isbn;
    private String title;
    private String author;
    private String publisher;
    private int yearPublished;
    private BookCategory category;
    private boolean isAvailable;
    private int borrowCount;

    // Static variables
    // static int totalBooks
    static int totalBooks = 0;

    // Constructors dengan overloading
    // Multiple constructors
    public Book(String isbn, String title, String author, String publisher, int yearPublished, BookCategory category) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.yearPublished = yearPublished;
        this.category = category;
        this.isAvailable = true;
        this.borrowCount = 0;
        totalBooks++;
    }

    public Book(String isbn, String title, String author) {
        this(isbn, title, author, "Unknown Publisher", 2024, BookCategory.FICTION);
    }

    // Getter/Setter dengan validation
    // All getters and setters dengan appropriate validation
    public String getIsbn() {
        return isbn;
    }
    public void setIsbn(String isbn) {
        if (LibraryUtils.isValidISBN(isbn)) {
            this.isbn = isbn;
        } else {
            System.out.println("ISBN tidak valid!");
        }
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.trim().isEmpty()) {
            this.title = title;
        }
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author != null && !author.trim().isEmpty()) {
            this.author = author;
        }
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getYearPublished() {
        return yearPublished;
    }

    public void setYearPublished(int yearPublished) {
        if (yearPublished > 0 && yearPublished <= LocalDate.now().getYear()) {
            this.yearPublished = yearPublished;
        }
    }

    public BookCategory getCategory() {
        return category;
    }

    public void setCategory(BookCategory category) {
        this.category = category;
    }

    public boolean getIsAvailable() {
        return isAvailable;
    }

    public int getBorrowCount() {
        return borrowCount;
    }

    public void setBorrowCount(int borrowCount) {
        if (borrowCount >= 0) {
            this.borrowCount = borrowCount;
        }
    }

    // Business methods
    // borrowBook(), returnBook(), getPopularityScore()
    public boolean borrowBook() {
        if (isAvailable) {
            isAvailable = false;
            borrowCount++;
            return true;
        }
        return false;
    }

    public void returnBook() {
        isAvailable = true;
    }

    public int getPopularityScore() {
        return borrowCount;
    }

    // Utility methods
    // displayBookInfo(), isClassic(), getAgeInYears()
    public void displayBookInfo() {
        System.out.println("----------------------------------------");
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Publisher: " + publisher);
        System.out.println("Year: " + yearPublished + " (" + getAgeInYears() + " tahun)");
        System.out.println("Category: " + category);
        System.out.println("Available: " + (isAvailable ? "Yes" : "No"));
        System.out.println("Borrow Count: " + borrowCount);
        System.out.println("Classic: " + (isClassic() ? "Yes" : "No"));
        System.out.println("----------------------------------------");
    }

    public boolean isClassic() {
        // Buku dianggap klasik jika sudah berumur lebih dari 50 tahun
        return getAgeInYears() > 50;
    }

    public int getAgeInYears() {
        return LocalDate.now().getYear() - yearPublished;
    }
}

// Implementasikan class Member
class Member {
    // Private instance variables
    // memberId, name, email, phone, address, joinDate, membershipType, isActive
    private String memberId;
    private String name;
    private String email;
    private String phone;
    private String address;
    private LocalDate joinDate;
    private MembershipType membershipType;
    private boolean isActive;

    // Static variables
    // static int totalMembers, static final int MAX_BOOKS_ALLOWED
    static int totalMembers = 0;
    static final int MAX_BOOKS_ALLOWED = 5;


    // Constructors
    // Constructor dengan validation
    public Member(String memberId, String name, String email, String phone, String address, MembershipType membershipType) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.joinDate = LocalDate.now();
        this.membershipType = membershipType;
        this.isActive = true;
        totalMembers++;
    }


    // Getter/Setter
    // With appropriate validation
    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name != null && !name.trim().isEmpty()) {
            this.name = name;
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (LibraryUtils.isValidEmail(email)) {
            this.email = email;
        } else {
            System.out.println("Email tidak valid!");
        }
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public LocalDate getJoinDate() {
        return joinDate;
    }

    public MembershipType getMembershipType() {
        return membershipType;
    }

    public void setMembershipType(MembershipType membershipType) {
        this.membershipType = membershipType;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }

    // Business methods
    // canBorrowMore(), calculateMembershipDuration(), upgradeMembership()
    public boolean canBorrowMore(int currentBorrowedBooks) {
        int maxAllowed = membershipType.getMaxBooks();
        return isActive && currentBorrowedBooks < maxAllowed;
    }

    public long calculateMembershipDuration() {
        return ChronoUnit.DAYS.between(joinDate, LocalDate.now());
    }

    public void upgradeMembership(MembershipType newType) {
        System.out.println("Upgrading " + name + " dari " + membershipType + " ke " + newType);
        this.membershipType = newType;
    }

    public void displayMemberInfo() {
        System.out.println("----------------------------------------");
        System.out.println("Member ID: " + memberId);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
        System.out.println("Address: " + address);
        System.out.println("Join Date: " + LibraryUtils.formatDate(joinDate));
        System.out.println("Membership Type: " + membershipType);
        System.out.println("Active: " + isActive);
        System.out.println("Duration: " + calculateMembershipDuration() + " days");
        System.out.println("----------------------------------------");
    }
}

// Implementasikan class BorrowRecord
class BorrowRecord {
    // Private variables
    // recordId, memberId, isbn, borrowDate, dueDate, returnDate, fine
    private String recordId;
    private String memberId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private double fine;

    // Static variables
    // static int totalRecords
    static int totalRecords = 0;

    // Constructor
    // Constructor dengan auto-calculation due date
    public BorrowRecord(String recordId, String memberId, String isbn, LocalDate borrowDate, int loanPeriodDays) {
        this.recordId = recordId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.dueDate = borrowDate.plusDays(loanPeriodDays);
        this.returnDate = null;
        this.fine = 0.0;
        totalRecords++;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getIsbn() {
        return isbn;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public double getFine() {
        return fine;
    }

    // Methods
    // calculateFine(), isOverdue(), returnBook(), extendLoan()
    public double calculateFine() {
        if (returnDate == null) {
            // Belum dikembalikan, hitung dari sekarang
            long daysLate = ChronoUnit.DAYS.between(dueDate, LocalDate.now());
            if (daysLate > 0) {
                fine = LibraryUtils.calculateLateFee((int) daysLate);
            }
        } else {
            // Sudah dikembalikan
            long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
            if (daysLate > 0) {
                fine = LibraryUtils.calculateLateFee((int) daysLate);
            }
        }
        return fine;
    }

    public boolean isOverdue() {
        if (returnDate == null) {
            return LocalDate.now().isAfter(dueDate);
        }
        return false; // Sudah dikembalikan
    }

    public boolean returnBook() {
        if (returnDate == null) {
            returnDate = LocalDate.now();
            calculateFine();
            return true;
        }
        return false;
    }

    public boolean extendLoan(int additionalDays) {
        if (returnDate == null && !isOverdue()) {
            dueDate = dueDate.plusDays(additionalDays);
            System.out.println("Loan extended! New due date: " + LibraryUtils.formatDate(dueDate));
            return true;
        }
        System.out.println("Cannot extend: Book already returned or overdue");
        return false;
    }

    public void displayRecordInfo() {
        System.out.println("Record ID: " + recordId);
        System.out.println("Member ID: " + memberId);
        System.out.println("ISBN: " + isbn);
        System.out.println("Borrow Date: " + LibraryUtils.formatDate(borrowDate));
        System.out.println("Due Date: " + LibraryUtils.formatDate(dueDate));
        System.out.println("Return Date: " + (returnDate != null ? LibraryUtils.formatDate(returnDate) : "Not returned"));
        System.out.println("Overdue: " + isOverdue());
        System.out.println("Fine: Rp " + calculateFine());
    }
}

// Implementasikan class Library
class Library {
    // Private variables untuk collections
    // ArrayList<Book> books, ArrayList<Member> members, ArrayList<BorrowRecord> borrowRecords
    private ArrayList<Book> books;
    private ArrayList<Member> members;
    private ArrayList<BorrowRecord> borrowRecords;

    // Static variables
    // static String libraryName, static final double FINE_PER_DAY
    static String libraryName = "Default Library";
    static final double FINE_PER_DAY = 1000.0;

    // Private variables untuk business logic
    // maxBooksPerMember, loanPeriodDays
    private int maxBooksPerMember;
    private int loanPeriodDays;

    // Constructor
    // Initialize collections dan set library parameters
    public Library(String name, int maxBooksPerMember, int loanPeriodDays) {
        libraryName = name;
        this.maxBooksPerMember = maxBooksPerMember;
        this.loanPeriodDays = loanPeriodDays;
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
        this.borrowRecords = new ArrayList<>();
        System.out.println("Library '" + libraryName + "' initialized");
    }

    // Book management methods
    // addBook(), removeBook(), searchBooks(), getAvailableBooks()
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }

    public boolean removeBook(String isbn) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getIsbn().equals(isbn)) {
                books.remove(i);
                System.out.println("Book removed: " + isbn);
                return true;
            }
        }
        System.out.println("Book not found: " + isbn);
        return false;
    }

    public ArrayList<Book> searchBooks(String keyword) {
        ArrayList<Book> results = new ArrayList<>();
        String lowerKeyword = keyword.toLowerCase();

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(lowerKeyword) ||
                    book.getAuthor().toLowerCase().contains(lowerKeyword) ||
                    book.getIsbn().contains(keyword)) {
                results.add(book);
            }
        }
        return results;
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (book.getIsAvailable()) {
                available.add(book);
            }
        }
        return available;
    }

    // Member management methods
    // registerMember(), updateMember(), getMemberById(), getActiveMembers()
    public void registerMember(Member member) {
        members.add(member);
        System.out.println("Member registered: " + member.getName());
    }

    public boolean updateMember(String memberId, String newEmail, String newPhone) {
        Member member = getMemberById(memberId);
        if (member != null) {
            member.setEmail(newEmail);
            member.setPhone(newPhone);
            System.out.println("Member updated: " + memberId);
            return true;
        }
        return false;
    }

    public Member getMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equals(memberId)) {
                return member;
            }
        }
        return null;
    }

    public ArrayList<Member> getActiveMembers() {
        ArrayList<Member> activeMembers = new ArrayList<>();
        for (Member member : members) {
            if (member.isActive()) {
                activeMembers.add(member);
            }
        }
        return activeMembers;
    }

    // Borrowing methods
    // borrowBook(), returnBook(), extendLoan(), calculateFine()
    public boolean borrowBook(String memberId, String isbn) {
        if (!isValidMember(memberId)) {
            System.out.println("Invalid or inactive member!");
            return false;
        }

        if (!isBookAvailable(isbn)) {
            System.out.println("Book not available!");
            return false;
        }

        int currentBorrowed = getCurrentBorrowedCount(memberId);
        Member member = getMemberById(memberId);

        if (!member.canBorrowMore(currentBorrowed)) {
            System.out.println("Member sudah mencapai limit peminjaman!");
            return false;
        }

        Book book = getBookByIsbn(isbn);
        if (book.borrowBook()) {
            String recordId = "R" + String.format("%04d", BorrowRecord.totalRecords + 1);
            BorrowRecord record = new BorrowRecord(recordId, memberId, isbn, LocalDate.now(), loanPeriodDays);
            borrowRecords.add(record);
            System.out.println("✓ Book borrowed successfully!");
            System.out.println("  Title: " + book.getTitle());
            System.out.println("  Due date: " + LibraryUtils.formatDate(record.getDueDate()));
            return true;
        }

        return false;
    }

    public boolean returnBook(String memberId, String isbn) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId) && record.getIsbn().equals(isbn) && record.getReturnDate() == null) {

                record.returnBook();
                Book book = getBookByIsbn(isbn);
                book.returnBook();

                double fine = record.getFine();
                System.out.println("✓ Book returned successfully!");
                System.out.println("  Title: " + book.getTitle());
                if (fine > 0) {
                    System.out.println("  Fine: Rp " + fine);
                } else {
                    System.out.println("  No fine (returned on time)");
                }
                return true;
            }
        }
        System.out.println("Borrow record not found!");
        return false;
    }

    public boolean extendLoan(String memberId, String isbn, int additionalDays) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId) && record.getIsbn().equals(isbn) && record.getReturnDate() == null) {
                return record.extendLoan(additionalDays);
            }
        }
        return false;
    }

    public double calculateFine(String memberId, String isbn) {
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId) &&
                    record.getIsbn().equals(isbn)) {
                return record.calculateFine();
            }
        }
        return 0.0;
    }

    // Reporting methods
    // generatePopularBooksReport(), generateActiveMembersReport(), generateOverdueReport()
    public void generatePopularBooksReport() {
        // Sort books by borrow count
        ArrayList<Book> sortedBooks = new ArrayList<>(books);

        // Simple bubble sort
        for (int i = 0; i < sortedBooks.size() - 1; i++) {
            for (int j = 0; j < sortedBooks.size() - i - 1; j++) {
                if (sortedBooks.get(j).getBorrowCount() < sortedBooks.get(j + 1).getBorrowCount()) {
                    Book temp = sortedBooks.get(j);
                    sortedBooks.set(j, sortedBooks.get(j + 1));
                    sortedBooks.set(j + 1, temp);
                }
            }
        }

        System.out.println("Top 5 Popular Books:");
        int count = Math.min(5, sortedBooks.size());
        for (int i = 0; i < count; i++) {
            Book book = sortedBooks.get(i);
            System.out.println((i + 1) + ". " + book.getTitle() +
                    " (Borrowed: " + book.getBorrowCount() + " times)");
        }
    }

    public void generateActiveMembersReport() {
        ArrayList<Member> activeMembers = getActiveMembers();
        System.out.println("Active Members: " + activeMembers.size());
        for (Member member : activeMembers) {
            int borrowed = getCurrentBorrowedCount(member.getMemberId());
            System.out.println("- " + member.getName() +
                    " (" + member.getMembershipType() +
                    ") - Currently borrowed: " + borrowed);
        }
    }

    public void generateOverdueReport() {
        System.out.println("Overdue Books:");
        boolean hasOverdue = false;

        for (BorrowRecord record : borrowRecords) {
            if (record.isOverdue()) {
                hasOverdue = true;
                Book book = getBookByIsbn(record.getIsbn());
                Member member = getMemberById(record.getMemberId());
                System.out.println("- " + book.getTitle() +
                        " borrowed by " + member.getName() +
                        " (Due: " + LibraryUtils.formatDate(record.getDueDate()) +
                        ", Fine: Rp " + record.calculateFine() + ")");
            }
        }

        if (!hasOverdue) {
            System.out.println("No overdue books!");
        }
    }

    // Utility methods
    // displayLibraryStats(), backup(), maintenance()
    public void displayLibraryStats() {
        System.out.println("Library: " + libraryName);
        System.out.println("Total Books: " + books.size());
        System.out.println("Available Books: " + getAvailableBooks().size());
        System.out.println("Total Members: " + members.size());
        System.out.println("Active Members: " + getActiveMembers().size());
        System.out.println("Total Borrow Records: " + borrowRecords.size());
        System.out.println("Loan Period: " + loanPeriodDays + " days");
        System.out.println("Fine per Day: Rp " + FINE_PER_DAY);
    }

    public void backup() {
        System.out.println("Backing up library data...");
        System.out.println("- Books: " + books.size() + " records");
        System.out.println("- Members: " + members.size() + " records");
        System.out.println("- Borrow Records: " + borrowRecords.size() + " records");
        System.out.println("✓ Backup completed successfully!");
    }

    public void maintenance() {
        System.out.println("Running system maintenance...");

        int cleaned = 0;
        ArrayList<BorrowRecord> toRemove = new ArrayList<>();

        for (BorrowRecord record : borrowRecords) {
            if (record.getReturnDate() != null) {
                long daysSinceReturn = ChronoUnit.DAYS.between(record.getReturnDate(), LocalDate.now());
                if (daysSinceReturn > 30) {
                    toRemove.add(record);
                    cleaned++;
                }
            }
        }

        borrowRecords.removeAll(toRemove);

        System.out.println("- Cleaned " + cleaned + " old records");
        System.out.println("- Checked " + books.size() + " books");
        System.out.println("- Verified " + members.size() + " members");
        System.out.println("✓ Maintenance completed!");
    }

    // Private helper methods
    // private boolean isValidMember(), private boolean isBookAvailable()
    private boolean isValidMember(String memberId) {
        Member member = getMemberById(memberId);
        return member != null && member.isActive();
    }

    private boolean isBookAvailable(String isbn) {
        Book book = getBookByIsbn(isbn);
        return book != null && book.getIsAvailable();
    }

    private Book getBookByIsbn(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }
        return null;
    }

    private int getCurrentBorrowedCount(String memberId) {
        int count = 0;
        for (BorrowRecord record : borrowRecords) {
            if (record.getMemberId().equals(memberId) && record.getReturnDate() == null) {
                count++;
            }
        }
        return count;
    }
}

// Implementasikan class LibraryUtils (static utility class)
class LibraryUtils {
    // Constants
    // static final variables untuk berbagai konstanta
    static final double FINE_PER_DAY = 1000.0;
    static final int MAX_LOAN_PERIOD = 30;
    static final int MIN_LOAN_PERIOD = 7;
    static final String DATE_FORMAT = "dd-MM-yyyy";

    private LibraryUtils() {
        // Utility class tidak boleh di-instantiate
    }

    // Static utility methods
    // static boolean isValidISBN(), static boolean isValidEmail()
    static boolean isValidISBN(String isbn) {
        // ISBN-13 format: 978-X-XX-XXXXXX-X
        if (isbn == null) return false;

        // Remove hyphens untuk validasi
        String cleanIsbn = isbn.replace("-", "");

        // ISBN-13 harus 13 digit
        if (cleanIsbn.length() != 13) return false;

        // Cek apakah semua karakter adalah digit
        for (char c : cleanIsbn.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }

        return true;
    }
    static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) return false;

        // Simple email validation
        // Harus ada @ dan . setelah @
        int atIndex = email.indexOf('@');
        int dotIndex = email.lastIndexOf('.');

        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < email.length() - 1;
    }
    // static String formatDate(), static double calculateLateFee()
    static String formatDate(LocalDate date) {
        if (date == null) return "N/A";

        // Format: dd-MM-yyyy
        int day = date.getDayOfMonth();
        int month = date.getMonthValue();
        int year = date.getYear();

        return String.format("%02d-%02d-%d", day, month, year);
    }

    static double calculateLateFee(int daysLate) {
        if (daysLate <= 0) return 0.0;

        // Denda bertambah per hari
        double baseFee = daysLate * FINE_PER_DAY;

        // Tambahan denda jika terlambat lebih dari 7 hari
        if (daysLate > 7) {
            baseFee += (daysLate - 7) * 500.0; // Extra Rp 500 per hari setelah 7 hari
        }

        return baseFee;
    }

    static String generateMemberId() {
        // Generate random member ID
        int random = (int) (Math.random() * 9000) + 1000;
        return "M" + random;
    }

    static String generateRecordId() {
        // Generate random record ID
        int random = (int) (Math.random() * 9000) + 1000;
        return "R" + random;
    }

    static boolean isWeekend(LocalDate date) {
        // Cek apakah hari Sabtu atau Minggu
        String dayOfWeek = date.getDayOfWeek().toString();
        return dayOfWeek.equals("SATURDAY") || dayOfWeek.equals("SUNDAY");
    }

    static int calculateBusinessDays(LocalDate start, LocalDate end) {
        // Hitung hari kerja antara dua tanggal (exclude weekend)
        int businessDays = 0;
        LocalDate current = start;

        while (!current.isAfter(end)) {
            if (!isWeekend(current)) {
                businessDays++;
            }
            current = current.plusDays(1);
        }

        return businessDays;
    }


    // Private constructor
    // private LibraryUtils() { }
}

// Implementasikan enum untuk BookCategory
enum BookCategory {
    // FICTION, NON_FICTION, SCIENCE, HISTORY, BIOGRAPHY, etc.
    FICTION("Fiction", "Novel, cerita fiksi"),
    NON_FICTION("Non-Fiction", "Buku berdasarkan fakta"),
    SCIENCE("Science", "Buku sains dan teknologi"),
    HISTORY("History", "Buku sejarah"),
    BIOGRAPHY("Biography", "Biografi dan autobiografi"),
    CHILDREN("Children", "Buku anak-anak"),
    REFERENCE("Reference", "Buku referensi"),
    TEXTBOOK("Textbook", "Buku pelajaran"),
    MAGAZINE("Magazine", "Majalah");

    private String displayName;
    private String description;

    BookCategory(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return displayName;
    }
}

// Implementasikan enum untuk MembershipType
enum MembershipType {
    // STUDENT, FACULTY, PUBLIC dengan berbagai privileges
    STUDENT("Student", 5, 21, 0.5),
    FACULTY("Faculty", 10, 30, 0.3),
    PUBLIC("Public", 3, 14, 1.0);

    private String displayName;
    private int maxBooks;
    private int loanPeriodDays;
    private double fineMultiplier;

    MembershipType(String displayName, int maxBooks, int loanPeriodDays, double fineMultiplier) {
        this.displayName = displayName;
        this.maxBooks = maxBooks;
        this.loanPeriodDays = loanPeriodDays;
        this.fineMultiplier = fineMultiplier;
    }

    // Getter methods
    public String getDisplayName() {
        return displayName;
    }

    public int getMaxBooks() {
        return maxBooks;
    }

    public int getLoanPeriodDays() {
        return loanPeriodDays;
    }

    public double getFineMultiplier() {
        return fineMultiplier;
    }

    public double calculateFine(int daysLate) {
        return LibraryUtils.calculateLateFee(daysLate) * fineMultiplier;
    }

    @Override
    public String toString() {
        return displayName + " (Max: " + maxBooks + " books, " + loanPeriodDays + " days)";
    }
}
