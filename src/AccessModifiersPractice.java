public class AccessModifiersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Access Modifiers & Encapsulation
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * access modifiers, encapsulation, dan data protection.
         */

        // ===== MASALAH DENGAN PUBLIC VARIABLES =====
        System.out.println("=== MASALAH DENGAN PUBLIC VARIABLES ===");

        // Latihan 1: Tunjukkan masalah dengan public instance variables
        // Buat object dengan public variables
        // Tunjukkan bagaimana data bisa dirusak dari luar

        // Demonstrasikan masalah public variables
        BadExample bad = new BadExample("Lewis Hamilton", 30, 8000000, "lewisham@gmail.com");
        System.out.println("\nData awal BadExample:");
        bad.displayInfo();

        bad.age = -5;
        bad.salary = -1000000;
        bad.email = "ini-bukan-email";
        bad.name = "";

        System.out.println("\nSetelah diubah sembarangan (DATA RUSAK!):");
        bad.displayInfo();
        System.out.println("\nINI MASALAH BESAR! Data bisa dirusak dari luar class!");

        // ===== ENCAPSULATION SOLUTION =====
        System.out.println("\\n=== ENCAPSULATION SOLUTION ===");

        // Latihan 2: Implementasi encapsulation
        // Gunakan private variables dengan getter/setter
        // Tambahkan validasi dalam setter

        // Demonstrasikan encapsulation dengan class yang proper
        GoodExample good = new GoodExample("Oliver Bearmann", 28, 7500000, "Oliver@gmail.com");
        System.out.println("\nData awal GoodExample:");
        System.out.println("Nama: " + good.getName());
        System.out.println("Umur: " + good.getAge());
        System.out.println("Gaji: Rp " + good.getSalary());
        System.out.println("Email: " + good.getEmail());

        System.out.println("\n--- Mencoba ubah dengan nilai invalid ---");
        good.setAge(-5);
        good.setSalary(-1000000);
        good.setEmail("bukan-email");
        good.setName("");

        System.out.println("\n--- Mengubah dengan nilai valid ---");
        good.setAge(30);
        good.setSalary(9000000);
        good.setEmail("Oliver.Bearmann@gmail.com");

        System.out.println("\nData setelah diubah dengan validasi:");
        System.out.println("Nama: " + good.getName());
        System.out.println("Umur: " + good.getAge());
        System.out.println("Gaji: Rp " + good.getSalary());
        System.out.println("Email: " + good.getEmail());

        System.out.println("\n--- Business Methods ---");
        System.out.println("Sudah usia pensiun? " + good.isRetirementAge());
        System.out.println("Pajak yang harus dibayar: Rp " + good.calculateTax());

        // ===== ACCESS MODIFIER COMBINATIONS =====
        System.out.println("\\n=== ACCESS MODIFIER COMBINATIONS ===");

        // Latihan 3: Berbagai kombinasi access modifiers
        // Tunjukkan perbedaan private, public, protected, default

        // Implementasikan class dengan berbagai access modifiers
        AccessModifierDemo demo = new AccessModifierDemo();

        System.out.println("\n--- Akses dari luar class (main method) ---");

        System.out.println("Public field: " + demo.publicField);
        demo.publicMethod();

        System.out.println("Default field: " + demo.defaultField);
        demo.defaultMethod();

        System.out.println("Protected field: " + demo.protectedField);
        demo.protectedMethod();

        System.out.println("Private field dan method TIDAK bisa diakses dari sini!");

        System.out.println("\n--- Akses dari dalam class ---");
        demo.testAccess();

        // ===== GETTER/SETTER BEST PRACTICES =====
        System.out.println("\\n=== GETTER/SETTER BEST PRACTICES ===");

        // Latihan 4: Implementasi getter/setter yang proper
        // Naming conventions
        // Validation dalam setter
        // Read-only dan write-only properties

        // Implementasikan getter/setter yang proper
        BankAccountSecure account = new BankAccountSecure("ACC001", 1000000, "1234");

        System.out.println("\n--- Bank Account Secure ---");

        System.out.println("Nomor Rekening: " + account.getAccountNumber());
        System.out.println("Status Akun: " + account.getAccountStatus());

        System.out.println("\n--- Operasi Deposit ---");
        account.deposit(500000);
        account.deposit(-100000);

        System.out.println("\n--- Operasi Withdraw ---");
        account.withdraw(200000, "1234");
        account.withdraw(200000, "9999");

        System.out.println("\n--- Cek Saldo ---");
        account.checkBalance("1234");
        account.checkBalance("9999");

        System.out.println("\n--- Ganti PIN ---");
        account.changePin("1234", "5678");
        account.checkBalance("5678");

        System.out.println("\n--- Set Security Level ---");
        account.setSecurityLevel(3);
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class BadExample (dengan public variables)
class BadExample {
    // Semua variables public - tunjukkan masalahnya
    public String name;
    public int age;
    public double salary;
    public String email;

    // Constructor sederhana
    public BadExample(String name, int age, double salary, String email) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.email = email;
    }

    // Method untuk menunjukkan data corruption
    public void displayInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Umur: " + age);
        System.out.println("Gaji: Rp " + salary);
        System.out.println("Email: " + email);
    }
}

// Implementasikan class GoodExample (dengan encapsulation)
class GoodExample {
    // Private instance variables
    // private String name, age, salary, email
    private String name;
    private int age;
    private double salary;
    private String email;

    // Constructor
    // Constructor dengan parameter validation
    public GoodExample(String name, int age, double salary, String email) {
        setName(name);
        setAge(age);
        setSalary(salary);
        setEmail(email);
    }

    // Getter methods
    // Implementasikan getter methods yang proper
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public double getSalary() {
        return salary;
    }

    public String getEmail() {
        return email;
    }

    // Setter methods dengan validation
    // setName() - tidak boleh null/kosong
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("ERROR: Nama tidak boleh kosong!");
            return;
        }
        this.name = name;
    }
    // setAge() - harus antara 17-65
    public void setAge(int age) {
        if (age < 17 || age > 65) {
            System.out.println("ERROR: Umur harus antara 17-65 tahun!");
            return;
        }
        this.age = age;
    }
    // setSalary() - harus positif
    public void setSalary(double salary) {
        if (salary < 0) {
            System.out.println("ERROR: Gaji tidak boleh negatif!");
            return;
        }
        this.salary = salary;
    }
    // setEmail() - format email yang valid
    public void setEmail(String email) {
        if (!validateEmail(email)) {
            System.out.println("ERROR: Format email tidak valid!");
            return;
        }
        this.email = email;
    }

    // Business methods
    // validateEmail(String email)
    private boolean validateEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }
    // isRetirementAge()
    public boolean isRetirementAge() {
        return age >= 55;
    }
    // calculateTax()
    public double calculateTax() {
        return salary * 0.10;
    }
}

// Implementasikan class BankAccountSecure
class BankAccountSecure {
    // Private variables
    // accountNumber, balance, pin, isLocked
    private String accountNumber;
    private double balance;
    private String pin;
    private boolean isLocked;
    private int securityLevel;

    // Constructor
    // Constructor dengan validation
    public BankAccountSecure(String accountNumber, double balance, String pin) {
        this.accountNumber = accountNumber;
        this.balance = balance >= 0 ? balance : 0;
        this.pin = pin;
        this.isLocked = false;
        this.securityLevel = 1;
    }

    // Public interface methods
    // deposit(double amount)
    public void deposit(double amount) {
        if (isLocked) {
            System.out.println("Akun terkunci! Tidak bisa melakukan transaksi.");
            return;
        }

        if (!isValidAmount(amount)) {
            System.out.println("Jumlah deposit tidak valid!");
            return;
        }

        balance += amount;
        System.out.println("Deposit berhasil! Rp " + amount);
        System.out.println("Saldo sekarang: Rp " + balance);
    }
    // withdraw(double amount, String pin)
    public void withdraw(double amount, String pin) {
        if (isLocked) {
            System.out.println("Akun terkunci! Tidak bisa melakukan transaksi.");
            return;
        }

        if (!validatePin(pin)) {
            System.out.println("PIN salah! Penarikan gagal.");
            return;
        }

        if (!isValidAmount(amount)) {
            System.out.println("Jumlah penarikan tidak valid!");
            return;
        }

        if (amount > balance) {
            System.out.println("Saldo tidak cukup! Saldo Anda: Rp " + balance);
            return;
        }

        balance -= amount;
        System.out.println("Penarikan berhasil! Rp " + amount);
        System.out.println("Saldo sekarang: Rp " + balance);
    }
    // checkBalance(String pin)
    public void checkBalance(String pin) {
        if (isLocked) {
            System.out.println("Akun terkunci! Tidak bisa melakukan transaksi.");
            return;
        }

        if (!validatePin(pin)) {
            System.out.println("PIN salah! Tidak bisa cek saldo.");
            return;
        }

        System.out.println("Saldo Anda: Rp " + balance);
    }
    // changePin(String oldPin, String newPin)
    public void changePin(String oldPin, String newPin) {
        if (isLocked) {
            System.out.println("Akun terkunci! Tidak bisa mengubah PIN.");
            return;
        }

        if (!validatePin(oldPin)) {
            System.out.println("PIN lama salah! Gagal mengubah PIN.");
            return;
        }

        if (newPin == null || newPin.length() != 4) {
            System.out.println("PIN baru harus 4 digit!");
            return;
        }

        this.pin = newPin;
        System.out.println("PIN berhasil diubah!");
    }

    // Private helper methods
    // private boolean validatePin(String pin)
    private boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }
    // private void lockAccount()
    private void lockAccount() {
        this.isLocked = true;
        System.out.println("PERINGATAN: Akun telah dikunci karena aktivitas mencurigakan!");
    }
    // private boolean isValidAmount(double amount)
    private boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Read-only properties
    // getAccountNumber() - tanpa setter
    public String getAccountNumber() {
        return accountNumber;
    }
    // getAccountStatus()
    public String getAccountStatus() {
        return isLocked ? "Terkunci" : "Aktif";
    }

    // Write-only properties (jarang digunakan)
    // setSecurityLevel(int level) - tanpa getter
    public void setSecurityLevel(int level) {
        if (level >= 1 && level <= 5) {
            this.securityLevel = level;
            System.out.println("Security level diset ke: " + level);
        } else {
            System.out.println("Security level harus antara 1-5!");
        }
    }
}

// Implementasikan class AccessModifierDemo
class AccessModifierDemo {
    private String privateField = "Private";
    protected String protectedField = "Protected";
    String defaultField = "Default";
    public String publicField = "Public";

    private void privateMethod() {
        System.out.println("Private method called");
    }

    protected void protectedMethod() {
        System.out.println("Protected method called");
    }

    void defaultMethod() {
        System.out.println("Default method called");
    }

    public void publicMethod() {
        System.out.println("Public method called");
    }

    // Method untuk test accessibility dari dalam class
    public void testAccess() {
        // Panggil semua methods dan akses semua fields
        System.out.println("Dari dalam class, semua bisa diakses:");
        System.out.println("Private field: " + privateField);
        privateMethod();

        System.out.println("Protected field: " + protectedField);
        protectedMethod();

        System.out.println("Default field: " + defaultField);
        defaultMethod();

        System.out.println("Public field: " + publicField);
        publicMethod();
    }
}
