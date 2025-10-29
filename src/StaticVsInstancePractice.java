public class StaticVsInstancePractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Static vs Instance
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * perbedaan static dan instance members, kapan menggunakan masing-masing.
         */

        // ===== STATIC VARIABLES DEMO =====
        System.out.println("=== STATIC VARIABLES DEMO ===");

        // Latihan 1: Static variables sebagai shared data
        // Buat beberapa object dari class yang memiliki static counter
        // Tunjukkan bahwa static variable di-share oleh semua object

        // Demonstrasikan static variable sharing
        System.out.println("Total counter awal: " + Counter.getGlobalCount());

        Counter counter1 = new Counter("Counter 1");
        System.out.println("Setelah membuat counter1, global count: " + Counter.getGlobalCount());

        Counter counter2 = new Counter("Counter 2");
        System.out.println("Setelah membuat counter2, global count: " + Counter.getGlobalCount());

        Counter counter3 = new Counter("Counter 3");
        System.out.println("Setelah membuat counter3, global count: " + Counter.getGlobalCount());

        System.out.println("\nCounter1 instance count: " + counter1.getInstanceCount());
        System.out.println("Counter2 instance count: " + counter2.getInstanceCount());

        counter1.incrementInstance();
        counter1.incrementInstance();
        System.out.println("\nSetelah increment counter1 2x:");
        System.out.println("Counter1 instance count: " + counter1.getInstanceCount());
        System.out.println("Counter2 instance count: " + counter2.getInstanceCount());
        System.out.println("Global count tetap: " + Counter.getGlobalCount());

        // ===== STATIC METHODS DEMO =====
        System.out.println("\\n=== STATIC METHODS DEMO ===");

        // Latihan 2: Static methods sebagai utility functions
        // Implementasikan utility methods yang tidak butuh object
        // Tunjukkan cara memanggil static methods

        // Demonstrasikan static methods usage
        Counter.displayAppInfo();

        System.out.println("\nMenggunakan MathUtils:");
        double radius = 5.0;
        double luasLingkaran = MathUtils.calculateCircleArea(radius);
        System.out.println("Luas lingkaran dengan radius " + radius + " = " + luasLingkaran);

        double jarak = MathUtils.calculateDistance(0, 0, 3, 4);
        System.out.println("Jarak dari (0,0) ke (3,4) = " + jarak);

        int angka = 17;
        System.out.println("Apakah " + angka + " bilangan prima? " + MathUtils.isPrime(angka));

        int n = 5;
        System.out.println("Faktorial dari " + n + " = " + MathUtils.factorial(n));

        double hasil = MathUtils.power(2, 10);
        System.out.println("2 pangkat 10 = " + hasil);

        // ===== STATIC VS INSTANCE COMPARISON =====
        System.out.println("\\n=== STATIC VS INSTANCE COMPARISON ===");

        // Latihan 3: Perbandingan langsung static vs instance
        // Tunjukkan memory usage difference
        // Performance comparison

        // Implementasikan perbandingan
        System.out.println("STATIC: Satu copy untuk semua object, shared memory");
        System.out.println("INSTANCE: Setiap object punya copy sendiri\n");

        Student.setUniversityName("Universitas Indonesia");

        Student mhs1 = new Student("2481041", "Josef", "Teknik Informatika", 3.78);
        Student mhs2 = new Student("2481014", "Eben", "Sistem Informasi", 3.67);
        Student mhs3 = new Student("2432059", "Saroha", "Akuntansi", 3.63);

        System.out.println("Total mahasiswa (static): " + Student.getTotalStudents());
        System.out.println("Universitas (static): " + Student.getUniversityName());

        System.out.println("\nData per mahasiswa (instance):");
        mhs1.displayStudentInfo();
        mhs2.displayStudentInfo();
        mhs3.displayStudentInfo();

        // ===== STATIC INITIALIZATION =====
        System.out.println("\\n=== STATIC INITIALIZATION ===");

        // Latihan 4: Static initialization blocks
        // Tunjukkan kapan static variables diinisialisasi
        // Static blocks vs static variable initialization

        // Demonstrasikan static initialization
        System.out.println("DatabaseConnection akan menjalankan static block saat pertama kali diakses:");
        DatabaseConnection conn1 = DatabaseConnection.getConnection();
        System.out.println("Connection 1 ID: " + conn1.connectionId);

        DatabaseConnection conn2 = DatabaseConnection.getConnection();
        System.out.println("Connection 2 ID: " + conn2.connectionId);

        System.out.println("Active connections: " + DatabaseConnection.getActiveConnectionCount());

        // ===== BEST PRACTICES =====
        System.out.println("\\n=== BEST PRACTICES ===");

        // Latihan 5: Kapan menggunakan static vs instance
        // Constants (static final)
        // Utility methods (static)
        // Counters/global state (static)
        // Object-specific data (instance)

        // Implementasikan best practices examples
        System.out.println("GUNAKAN STATIC untuk:");
        System.out.println("1. Constants: MathUtils.PI = " + MathUtils.PI);
        System.out.println("2. Utility methods: MathUtils.calculateCircleArea()");
        System.out.println("3. Counters/shared data: Counter.globalCount");
        System.out.println("4. Factory methods: DatabaseConnection.getConnection()");

        System.out.println("\nGUNAKAN INSTANCE untuk:");
        System.out.println("1. Data unik per object: Student.nama, Student.gpa");
        System.out.println("2. Behavior yang bekerja dengan data object: student.updateGPA()");
        System.out.println("3. State yang berbeda untuk setiap object: counter.instanceCount");
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class Counter dengan static dan instance counters
class Counter {
    // Static variables
    // static int globalCount
    // static final String APP_NAME
    static int globalCount = 0;
    static final String APP_NAME = "Counter Application v1.0";

    // Instance variables
    // int instanceCount
    // String counterName
    int instanceCount = 0;
    String counterName;

    // Static initialization block
    // static { ... }
    static {
        System.out.println("Static block dijalankan! Inisialisasi Counter class...");
        globalCount = 0;
    }

    // Constructor
    // Increment both static dan instance counters
    public Counter(String name) {
        this.counterName = name;
        globalCount++; // Static variable naik untuk semua object
        instanceCount = 0; // Instance variable mulai dari 0 untuk setiap object
        System.out.println("Counter '" + name + "' dibuat. Global count sekarang: " + globalCount);
    }

    // Static methods
    // static int getGlobalCount()
    static int getGlobalCount() {
        return globalCount;
    }
    // static void resetGlobalCount()
    static void resetGlobalCount() {
        globalCount = 0;
        System.out.println("Global count telah direset ke 0");
    }
    // static void displayAppInfo()
    static void displayAppInfo() {
        System.out.println("Aplikasi: " + APP_NAME);
        System.out.println("Total counter dibuat: " + globalCount);
    }

    // Instance methods
    // int getInstanceCount()
    int getInstanceCount() {
        return instanceCount;
    }
    // void incrementInstance()
    void incrementInstance() {
        instanceCount++;
    }
    // void displayCounterInfo()
    void displayCounterInfo() {
        System.out.println("Counter Name: " + counterName);
        System.out.println("Instance Count: " + instanceCount);
        System.out.println("Global Count: " + globalCount);
    }
}

// Implementasikan class MathUtils dengan static utility methods
class MathUtils {
    // Constants
    // static final double PI
    // static final double E
    static final double PI = 3.14159265359;
    static final double E = 2.71828182846;

    private MathUtils() {
        // Tidak bisa membuat instance dari utility class
    }

    // Static utility methods
    // static double calculateCircleArea(double radius)
    static double calculateCircleArea(double radius) {
        return PI * radius * radius;
    }
    // static double calculateDistance(double x1, double y1, double x2, double y2)
    static double calculateDistance(double x1, double y1, double x2, double y2) {
        double dx = x2 - x1;
        double dy = y2 - y1;
        return Math.sqrt(dx * dx + dy * dy);
    }
    // static boolean isPrime(int number)
    static boolean isPrime(int number) {
        if (number <= 1) return false;
        if (number == 2) return true;
        if (number % 2 == 0) return false;

        for (int i = 3; i <= Math.sqrt(number); i += 2) {
            if (number % i == 0) return false;
        }
        return true;
    }
    // static int factorial(int n)
    static int factorial(int n) {
        if (n < 0) return -1; // Error case
        if (n == 0 || n == 1) return 1;

        int result = 1;
        for (int i = 2; i <= n; i++) {
            result *= i;
        }
        return result;
    }
    // static double power(double base, int exponent)
    static double power(double base, int exponent) {
        if (exponent == 0) return 1;
        if (exponent < 0) {
            return 1.0 / power(base, -exponent);
        }

        double result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    // Private constructor (utility class)
    // private MathUtils() { ... }
}

// Implementasikan class DatabaseConnection dengan static connection pool
class DatabaseConnection {
    // Static variables untuk connection pool
    // static int maxConnections
    // static int activeConnections
    // static boolean isInitialized
    static int maxConnections = 5;
    static int activeConnections = 0;
    static boolean isInitialized = false;

    // Instance variables
    // String connectionId
    // boolean isConnected
    // String database
    String connectionId;
    boolean isConnected = false;
    String database = "default_db";

    // Static initialization
    // static block untuk setup connection pool
    static {
        System.out.println("=== Database Connection Pool Initialization ===");
        System.out.println("Max connections: " + maxConnections);
        isInitialized = true;
    }

    private DatabaseConnection(String id) {
        this.connectionId = id;
    }


    // Static methods untuk connection management
    // static DatabaseConnection getConnection()
    static DatabaseConnection getConnection() {
        if (activeConnections >= maxConnections) {
            System.out.println("Maksimum koneksi tercapai!");
            return null;
        }

        activeConnections++;
        DatabaseConnection conn = new DatabaseConnection("CONN-" + activeConnections);
        conn.connect();
        return conn;
    }
    // static void closeAllConnections()
    static void closeAllConnections() {
        System.out.println("Menutup semua koneksi...");
        activeConnections = 0;
    }
    // static int getActiveConnectionCount()
    static int getActiveConnectionCount() {
        return activeConnections;
    }

    // Instance methods
    // void connect()
    void connect() {
        this.isConnected = true;
        System.out.println("Connection " + connectionId + " berhasil terhubung ke " + database);
    }
    // void disconnect()
    void disconnect() {
        this.isConnected = false;
        activeConnections--;
        System.out.println("Connection " + connectionId + " terputus");
    }
    // void executeQuery(String query)
    void executeQuery(String query) {
        if (isConnected) {
            System.out.println("[" + connectionId + "] Executing: " + query);
        } else {
            System.out.println("Error: Connection belum terhubung!");
        }
    }
}

// Implementasikan class Student dengan mixed static/instance
class Student {
    // Static variables
    // static String universityName
    // static int totalStudents
    static String universityName = "Universitas Default";
    static int totalStudents = 0;

    // Instance variables
    // String studentId, name, major
    // double gpa
    String studentId;
    String name;
    String major;
    double gpa;

    // Constructor
    // Increment totalStudents
    public Student(String studentId, String name, String major, double gpa) {
        this.studentId = studentId;
        this.name = name;
        this.major = major;
        this.gpa = gpa;
        totalStudents++;
    }

    // Static methods
    // static int getTotalStudents()
    static int getTotalStudents() {
        return totalStudents;
    }
    // static void setUniversityName(String name)
    static void setUniversityName(String name) {
        universityName = name;
    }
    // static String getUniversityName()
    static String getUniversityName() {
        return universityName;
    }

    // Instance methods
    // void updateGPA(double newGPA)
    void updateGPA(double newGPA) {
        if (newGPA >= 0.0 && newGPA <= 4.0) {
            this.gpa = newGPA;
            System.out.println("GPA " + name + " diupdate menjadi: " + gpa);
        } else {
            System.out.println("GPA tidak valid! Harus antara 0.0 - 4.0");
        }
    }

    // void displayStudentInfo()
    void displayStudentInfo() {
        System.out.println("ID: " + studentId + " | Nama: " + name + " | Jurusan: " + major + " | GPA: " + gpa + " | " + (isHonorStudent() ? "Honor Student" : "Regular Student"));
    }
    // boolean isHonorStudent()
    boolean isHonorStudent() {
        return gpa >= 3.5;
    }
}
