import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class InstanceMembersPractice {
    public static void main(String[] args) {
        /*
         * PRAKTIK HANDS-ON: Instance Variables & Methods
         *
         * Instruksi: Lengkapi semua latihan di bawah ini untuk menguasai
         * instance variables, instance methods, dan perbedaannya dengan static.
         */

        // ===== INSTANCE VARIABLES BASICS =====
        System.out.println("=== INSTANCE VARIABLES BASICS ===");

        // Latihan 1: Memahami instance variables
        // Buat beberapa object dari class BankAccount
        // Tunjukkan bahwa setiap object memiliki data sendiri

        // Buat 3 object BankAccount dengan data berbeda
        BankAccount account1 = new BankAccount("ACC01", "Max Verstappen", 5000000, "Tabungan");
        BankAccount account2 = new BankAccount("ACC02", "George Russel", 3000000, "Tabungan");
        BankAccount account3 = new BankAccount("ACC03", "Kimi Antonelli", 1000000, "Giro");

        // Tampilkan saldo masing-masing account
        System.out.println("Saldo Account 1: Rp " + account1.getBalance());
        System.out.println("Saldo Account 2: Rp " + account2.getBalance());
        System.out.println("Saldo Account 3: Rp " + account3.getBalance());

        // Lakukan transaksi pada masing-masing account
        System.out.println("--- Melakukan Transaksi ---");
        account1.deposit(500000);
        account2.withdraw(200000);
        account3.deposit(1000000);

        // Tunjukkan bahwa perubahan pada satu object tidak mempengaruhi yang lain
        System.out.println("\nSetelah Transaksi:");
        System.out.println("Saldo Account 1: Rp " + account1.getBalance());
        System.out.println("Saldo Account 2: Rp " + account2.getBalance());
        System.out.println("Saldo Account 3: Rp " + account3.getBalance());

        // ===== INSTANCE METHODS ADVANCED =====
        System.out.println("\\n=== INSTANCE METHODS ADVANCED ===");

        // Latihan 2: Instance methods yang bekerja dengan instance variables
        // Implementasikan berbagai jenis instance methods
        // Methods yang mengubah state object
        System.out.println("\n--- Methods yang mengubah state ---");
        account1.deactivateAccount();
        System.out.println("Status Account 1: " + account1.getAccountStatus());
        account1.activateAccount();
        System.out.println("Status Account 1 setelah aktivasi: " + account1.getAccountStatus());
        // Methods yang mengembalikan nilai berdasarkan state
        System.out.println("\n--- Methods yang mengembalikan nilai ---");
        double interest = account1.calculateInterest(0.05);
        System.out.println("Bunga untuk Account 1: Rp " + interest);
        // Methods yang berinteraksi dengan object lain

        // Demonstrasikan berbagai jenis instance methods
        System.out.println("\n--- Methods untuk display ---");
        account1.displayBalance();
        account2.printStatement();

        // ===== METHOD INTERACTION =====
        System.out.println("\\n=== METHOD INTERACTION ===");

        // Latihan 3: Methods yang memanggil methods lain
        // Buat methods yang memanggil methods lain dalam class yang sama
        // Demonstrasikan method chaining

        // Implementasikan method chaining dan interaction
        System.out.println("\n--- Informasi Lengkap Account ---");
        System.out.println(account1.getAccountInfo());

        // ===== OBJECT COLLABORATION =====
        System.out.println("\\n=== OBJECT COLLABORATION ===");

        // Latihan 4: Object yang berinteraksi dengan object lain
        // Implementasikan transfer uang antar account
        // Buat history transaksi

        // Implementasikan object collaboration
        System.out.println("\n--- Transfer Antar Account ---");
        System.out.println("Sebelum Transfer:");
        System.out.println("Account 1: Rp " + account1.getBalance());
        System.out.println("Account 2: Rp " + account2.getBalance());

        boolean transferSuccess = account1.transfer(account2, 1000000);

        System.out.println("\nSetelah Transfer:");
        System.out.println("Account 1: Rp " + account1.getBalance());
        System.out.println("Account 2: Rp " + account2.getBalance());
        System.out.println("Transfer berhasil? " + transferSuccess);
    }
}

// ===== CLASS DEFINITIONS =====

// Implementasikan class BankAccount
class BankAccount {
    // Instance variables
    // accountNumber, accountHolderName, balance, accountType, isActive
    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private String accountType;
    private boolean isActive;
    private ArrayList<Transaction> transactionHistory;

    // Constructor(s)
    // Buat multiple constructors

    public BankAccount(String accountNumber, String accountHolderName, double balance, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.accountType = accountType;
        this.isActive = true;
        this.transactionHistory = new ArrayList<>();

        // Catat transaksi pembukaan account
        addTransaction("OPEN", balance, "Pembukaan rekening");
    }

    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this(accountNumber, accountHolderName, balance, "Savings");
    }

    public BankAccount(String accountNumber, String accountHolderName) {
        this(accountNumber, accountHolderName, 0, "Savings");
    }

    // Instance methods untuk account operations
    // deposit(double amount)
    public void deposit(double amount) {
        if (!isActive) {
            System.out.println("Account tidak aktif. Tidak dapat melakukan deposit.");
            return;
        }

        if (amount <= 0) {
            System.out.println("Jumlah deposit harus lebih dari 0.");
            return;
        }

        this.balance += amount;
        addTransaction("DEPOSIT", amount, "Deposit ke rekening");
        System.out.println("Deposit berhasil. Saldo baru: Rp " + this.balance);
    }
    // withdraw(double amount) - with validation
    public boolean withdraw(double amount) {
        if (!isActive) {
            System.out.println("Account tidak aktif. Tidak dapat melakukan penarikan.");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Jumlah penarikan harus lebih dari 0.");
            return false;
        }

        if (!canWithdraw(amount)) {
            System.out.println("Saldo tidak mencukupi. Saldo saat ini: Rp " + this.balance);
            return false;
        }

        this.balance -= amount;
        addTransaction("WITHDRAW", amount, "Penarikan dari rekening");
        System.out.println("Penarikan berhasil. Saldo baru: Rp " + this.balance);
        return true;
    }
    // transfer(BankAccount target, double amount)
    public boolean transfer(BankAccount target, double amount) {
        if (!isActive) {
            System.out.println("Account tidak aktif. Tidak dapat melakukan transfer.");
            return false;
        }

        if (target == null || !target.isActive) {
            System.out.println("Account tujuan tidak valid atau tidak aktif.");
            return false;
        }

        if (!canWithdraw(amount)) {
            System.out.println("Saldo tidak mencukupi untuk transfer.");
            return false;
        }

        // Lakukan penarikan dari account ini
        this.balance -= amount;
        addTransaction("TRANSFER_OUT", amount, "Transfer ke " + target.accountNumber);

        // Lakukan deposit ke account tujuan
        target.balance += amount;
        target.addTransaction("TRANSFER_IN", amount, "Transfer dari " + this.accountNumber);

        System.out.println("Transfer Rp " + amount + " berhasil ke " + target.accountHolderName);
        return true;
    }
    // getBalance()
    public double getBalance() {
        return this.balance;
    }
    // getAccountInfo()
    public String getAccountInfo() {
        StringBuilder info = new StringBuilder();
        info.append("=========================================\n");
        info.append("  INFORMASI REKENING\n");
        info.append("=========================================\n");
        info.append("  No. Rekening : ").append(this.accountNumber).append("\n");
        info.append("  Pemegang     : ").append(this.accountHolderName).append("\n");
        info.append("  Jenis        : ").append(this.accountType).append("\n");
        info.append("  Saldo        : Rp ").append(String.format("%,.2f", this.balance)).append("\n");
        info.append("  Status       : ").append(getAccountStatus()).append("\n");
        info.append("  Transaksi    : ").append(transactionHistory.size()).append(" transaksi\n");
        info.append("==========================================");
        return info.toString();
    }
    // activateAccount() / deactivateAccount()
    public void activateAccount() {
        this.isActive = true;
        System.out.println("Account " + this.accountNumber + " telah diaktifkan.");
    }

    public void deactivateAccount() {
        this.isActive = false;
        System.out.println("Account " + this.accountNumber + " telah dinonaktifkan.");
    }

    // Instance methods untuk business logic
    // calculateInterest(double rate)
    public double calculateInterest(double rate) {
        if (rate < 0 || rate > 1) {
            System.out.println("Rate harus antara 0 dan 1 (0% - 100%)");
            return 0;
        }

        double interest = this.balance * rate;
        return interest;
    }
    // canWithdraw(double amount)
    public boolean canWithdraw(double amount) {
        return this.balance >= amount && amount > 0;
    }
    // getAccountStatus()
    public String getAccountStatus() {
        return this.isActive ? "AKTIF" : "NONAKTIF";
    }

    // Instance methods untuk formatting/display
    // displayBalance()
    public void displayBalance() {
        System.out.println("================================");
        System.out.println("  Saldo Rekening " + this.accountNumber);
        System.out.println("  Rp " + String.format("%,.2f", this.balance));
        System.out.println("===============================");
    }
    // printStatement()
    public void printStatement() {
        System.out.println("\n================================================================");
        System.out.println("  MUTASI REKENING - " + this.accountNumber);
        System.out.println("  Pemegang: " + this.accountHolderName);
        System.out.println("=================================================================");

        if (transactionHistory.isEmpty()) {
            System.out.println("  Belum ada transaksi.");
        } else {
            for (Transaction t : transactionHistory) {
                System.out.println("  " + t.toString());
            }
        }

        System.out.println("=============================================================");
        System.out.println("  Saldo Akhir: Rp " + String.format("%,.2f", this.balance));
        System.out.println("=============================================================");
    }

    private void addTransaction(String type, double amount, String description) {
        Transaction transaction = new Transaction(type, amount, description);
        this.transactionHistory.add(transaction);
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public String getAccountHolderName() {
        return this.accountHolderName;
    }
}

// Implementasikan class Transaction (untuk history)
class Transaction {
    // transactionId, type, amount, timestamp, description
    private static int transactionCounter = 1000;
    private String transactionId;
    private String type;
    private double amount;
    private LocalDateTime timestamp;
    private String description;

    // Constructor dan methods
    public Transaction(String type, double amount, String description) {
        this.transactionId = "TRX" + (++transactionCounter);
        this.type = type;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public String getType() {
        return this.type;
    }

    public double getAmount() {
        return this.amount;
    }

    public LocalDateTime getTimestamp() {
        return this.timestamp;
    }

    public String getDescription() {
        return this.description;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return String.format("%-12s | %-15s | Rp %,12.2f | %s",
                this.transactionId,
                this.type,
                this.amount,
                this.timestamp.format(formatter));
    }

}

// Implementasikan class Customer
class Customer {
    // customerId, name, phone, email, accounts[]
    private String customerId;
    private String name;
    private String phone;
    private String email;
    private ArrayList<BankAccount> accounts;

    // Methods untuk mengelola multiple accounts
    public Customer(String customerId, String name, String phone, String email) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.accounts = new ArrayList<>();
    }

    public Customer(String customerId, String name, String phone) {
        this(customerId, name, phone, "");
    }

    public void addAccount(BankAccount account) {
        if (account == null) {
            System.out.println("Account tidak valid.");
            return;
        }

        // Cek apakah account sudah ada
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber().equals(account.getAccountNumber())) {
                System.out.println("Account sudah terdaftar.");
                return;
            }
        }

        this.accounts.add(account);
        System.out.println("Account " + account.getAccountNumber() + " berhasil ditambahkan untuk " + this.name);
    }

    public boolean removeAccount(String accountNumber) {
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getAccountNumber().equals(accountNumber)) {
                accounts.remove(i);
                System.out.println("Account " + accountNumber + " berhasil dihapus.");
                return true;
            }
        }
        System.out.println("Account tidak ditemukan.");
        return false;
    }

    public double getTotalBalance() {
        double total = 0;
        for (BankAccount account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    public int getAccountCount() {
        return this.accounts.size();
    }

    public BankAccount findAccount(String accountNumber) {
        for (BankAccount account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public void displayCustomerInfo() {
        System.out.println("\n============================================");
        System.out.println("  INFORMASI NASABAH");
        System.out.println("==============================================");
        System.out.println("  ID Customer  : " + this.customerId);
        System.out.println("  Nama         : " + this.name);
        System.out.println("  Telepon      : " + this.phone);
        System.out.println("  Email        : " + (this.email.isEmpty() ? "-" : this.email));
        System.out.println("  Jumlah Akun  : " + this.accounts.size());
        System.out.println("==============================================");
        System.out.println("  DAFTAR REKENING:");

        if (accounts.isEmpty()) {
            System.out.println("  Belum ada rekening.");
        } else {
            for (BankAccount account : accounts) {
                System.out.println("  - " + account.getAccountNumber() +
                        " | Saldo: Rp " + String.format("%,.2f", account.getBalance()));
            }
        }
        System.out.println("============================================");
    }

    public void setPhone(String phone) {
        if (phone != null && !phone.isEmpty()) {
            this.phone = phone;
            System.out.println("Nomor telepon berhasil diupdate.");
        }
    }

    public void setEmail(String email) {
        if (email != null) {
            this.email = email;
            System.out.println("Email berhasil diupdate.");
        }
    }
}
