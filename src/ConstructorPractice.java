import java.time.LocalDate;

public class ConstructorPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Constructors
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * constructors, constructor overloading, dan keyword this.
         */

        // ===== DEFAULT VS CUSTOM CONSTRUCTOR =====
        System.out.println("=== DEFAULT VS CUSTOM CONSTRUCTOR ===");

        // Latihan 1: Memahami default constructor
        // Buat class dengan dan tanpa custom constructor
        // Tunjukkan perbedaan penggunaan default constructor

        // Demonstrasikan penggunaan default constructor
        SimpleClass obj1 = new SimpleClass();
        System.out.println("SimpleClass menggunakan default constructor dari Java");
        System.out.println("Nilai default - number: " + obj1.number + ", text: " + obj1.text);

        // ===== CONSTRUCTOR OVERLOADING =====
        System.out.println("\\n=== CONSTRUCTOR OVERLOADING ===");

        // Latihan 2: Multiple constructors untuk berbagai skenario
        // Implementasikan class Product dengan multiple constructors
        // Setiap constructor untuk kasus penggunaan yang berbeda

        // Buat object Product menggunakan berbagai constructors
        Product laptop = new Product("P001", "Laptop ASUS", "Laptop gaming dengan spesifikasi tinggi", 15000000, "Electronics", 10, "ASUS Indonesia");
        System.out.println("\nProduk 1 (Full Constructor):");
        laptop.displayProductInfo();

        Product mouse = new Product("P002", "Mouse Logitech", 250000);
        System.out.println("\nProduk 2 (Essential Constructor):");
        mouse.displayProductInfo();

        Product laptopCopy = new Product(laptop);
        System.out.println("\nProduk 3 (Copy Constructor):");
        laptopCopy.displayProductInfo();

        Product emptyProduct = new Product();
        System.out.println("\nProduk 4 (Default Constructor):");
        emptyProduct.displayProductInfo();

        System.out.println("\n--- Demonstrasi Methods Product ---");
        System.out.println("Laptop tersedia? " + laptop.isAvailable());
        laptop.updateStock(-5);
        laptop.applyDiscount(10);

        // ===== KEYWORD THIS =====
        System.out.println("\\n=== KEYWORD THIS ===");

        // Latihan 3: Penggunaan this dalam constructor dan methods
        // Demonstrasikan this untuk menghindari name collision
        // Gunakan this untuk memanggil constructor lain
        // Gunakan this untuk mereferensikan current object

        // Demonstrasikan berbagai penggunaan this
        Employee emp1 = new Employee("E001", "Yuki", "Tsunoda", "IT", "Software Engineer", 8000000, LocalDate.of(2020, 5, 15));
        System.out.println("\nEmployee 1 (Full Constructor):");
        System.out.println(emp1.getEmployeeInfo());

        // ===== CONSTRUCTOR CHAINING =====
        System.out.println("\\n=== CONSTRUCTOR CHAINING ===");

        // Latihan 4: Constructor yang memanggil constructor lain
        // Implementasikan constructor chaining dengan this()
        // Tunjukkan keuntungan constructor chaining

        // Implementasikan constructor chaining
        Employee emp2 = new Employee("E002", "Liam", "Lawson");
        System.out.println("\nEmployee 2 (Constructor Chaining - Minimal):");
        System.out.println(emp2.getEmployeeInfo());

        Employee emp3 = new Employee("E003", "Carlos", "Sainz", "Marketing");
        System.out.println("\nEmployee 3 (Constructor Chaining - Medium):");
        System.out.println(emp3.getEmployeeInfo());

        System.out.println("\n--- Demonstrasi Methods Employee ---");
        System.out.println("Nama lengkap: " + emp1.getFullName());
        System.out.println("Lama bekerja: " + emp1.calculateYearsOfService() + " tahun");
        emp1.giveRaise(15);

        // ===== INITIALIZATION ORDER =====
        System.out.println("\\n=== INITIALIZATION ORDER ===");

        // Latihan 5: Urutan inisialisasi object
        // Tunjukkan urutan eksekusi saat object dibuat
        // Instance variable initialization vs constructor

        // Demonstrasikan urutan inisialisasi
        System.out.println("\nMembuat object InitializationDemo:");
        InitializationDemo demo = new InitializationDemo("Test Value");
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class SimpleClass (tanpa custom constructor)
class SimpleClass {
    // Hanya instance variables, tanpa constructor
    int number;
    String text;
}

// Implementasikan class Product dengan constructor overloading
class Product {
    // Instance variables
    // productId, name, description, price, category, inStock, supplier
    private String productId;
    private String name;
    private String description;
    private double price;
    private String category;
    private int inStock;
    private String supplier;

    // Constructor 1: Full parameters
    // public Product(String productId, String name, String description, double price, String category, int inStock, String supplier)
    public Product(String productId, String name, String description, double price, String category, int inStock, String supplier) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
        this.inStock = inStock;
        this.supplier = supplier;
    }

    // Constructor 2: Essential parameters only
    // public Product(String productId, String name, double price)
    public Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.description = "Deskripsi belum tersedia";
        this.category = "Umum";
        this.inStock = 0;
        this.supplier = "Supplier belum ditentukan";
    }

    // Constructor 3: Copy constructor
    // public Product(Product other)
    public Product(Product other) {
        this.productId = other.productId;
        this.name = other.name;
        this.description = other.description;
        this.price = other.price;
        this.category = other.category;
        this.inStock = other.inStock;
        this.supplier = other.supplier;
    }

    // Constructor 4: Default constructor with default values
    // public Product()
    public Product() {
        this.productId = "P000";
        this.name = "Produk Baru";
        this.description = "Belum ada deskripsi";
        this.price = 0.0;
        this.category = "Belum dikategorikan";
        this.inStock = 0;
        this.supplier = "Belum ada supplier";
    }

    // Methods
    // displayProductInfo()
    public void displayProductInfo() {
        System.out.println("ID Produk: " + productId);
        System.out.println("Nama: " + name);
        System.out.println("Deskripsi: " + description);
        System.out.println("Harga: Rp " + price);
        System.out.println("Kategori: " + category);
        System.out.println("Stok: " + inStock);
        System.out.println("Supplier: " + supplier);
    }

    // updateStock(int quantity)
    public void updateStock(int quantity) {
        // Menggunakan this untuk mereferensikan instance variable
        this.inStock += quantity;
        if (quantity > 0) {
            System.out.println("Stok ditambah " + quantity + ". Stok sekarang: " + this.inStock);
        } else {
            System.out.println("Stok dikurangi " + Math.abs(quantity) + ". Stok sekarang: " + this.inStock);
        }
    }
    // applyDiscount(double percentage)
    public void applyDiscount(double percentage) {
        double discount = this.price * (percentage / 100);
        this.price -= discount;
        System.out.println("Diskon " + percentage + "% diterapkan. Harga baru: Rp " + this.price);
    }
    // isAvailable()
    public boolean isAvailable() {
        return this.inStock > 0;
    }
}

// Implementasikan class Employee dengan constructor chaining
class Employee {
    // Instance variables
    // employeeId, firstName, lastName, department, position, salary, hireDate
    private String employeeId;
    private String firstName;
    private String lastName;
    private String department;
    private String position;
    private double salary;
    private LocalDate hireDate;

    // Constructor chaining examples
    // Buat multiple constructors yang saling memanggil dengan this()
    public Employee(String employeeId, String firstName, String lastName, String department, String position, double salary, LocalDate hireDate) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.department = department;
        this.position = position;
        this.salary = salary;
        this.hireDate = hireDate;
    }

    public Employee(String employeeId, String firstName, String lastName, String department, String position) {
        this(employeeId, firstName, lastName, department, position, 5000000, LocalDate.now());
    }

    public Employee(String employeeId, String firstName, String lastName, String department) {
        this(employeeId, firstName, lastName, department, "Staff");
    }

    public Employee(String employeeId, String firstName, String lastName) {
        this(employeeId, firstName, lastName, "General");
    }

    // Methods
    // getFullName()
    public String getFullName() {
        return this.firstName + " " + this.lastName;
    }
    // calculateYearsOfService()
    public int calculateYearsOfService() {
        return LocalDate.now().getYear() - this.hireDate.getYear();
    }
    // getEmployeeInfo()
    public String getEmployeeInfo() {
        return "ID: " + employeeId + "\n" +
                "Nama: " + getFullName() + "\n" +
                "Department: " + department + "\n" +
                "Posisi: " + position + "\n" +
                "Gaji: Rp " + salary + "\n" +
                "Tanggal Masuk: " + hireDate;
    }
    // giveRaise(double percentage)
    public void giveRaise(double percentage) {
        double raise = this.salary * (percentage / 100);
        this.salary += raise;
        System.out.println("Kenaikan gaji " + percentage + "% diberikan.");
        System.out.println("Gaji baru: Rp " + this.salary);
    }
}

// Implementasikan class InitializationDemo
class InitializationDemo {
    // Tunjukkan instance variable initialization
    private String message = initMessage();
    private int counter = 100;
    // Tunjukkan urutan eksekusi constructor
    public InitializationDemo(String customMessage) {
        System.out.println("3. Constructor dijalankan");
        System.out.println("   Nilai counter dari instance variable: " + counter);
        System.out.println("   Custom message: " + customMessage);
        this.message = customMessage;
        System.out.println("4. Constructor selesai");
    }

    private String initMessage() {
        System.out.println("1. Instance variable 'message' diinisialisasi");
        return "Default Message";
    }
    // Tambahkan System.out.println di berbagai tempat untuk tracking
    {
        System.out.println("2. Instance initialization block dijalankan");
        System.out.println("   Counter sebelum constructor: " + counter);
    }
}
