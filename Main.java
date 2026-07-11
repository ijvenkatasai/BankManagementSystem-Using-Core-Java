import java.util.Scanner;

public class Main {
    private static final BankService bank = new BankService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Pre-populating seed users to fast-track stakeholder validation
        bank.registerUser("Alice Vance", "123 Main St", "555-0192", "pass1", 2000.00);
        bank.registerUser("Bob Miller", "456 Oak Ave", "555-0481", "pass2", 500.00);

        boolean runtimeActive = true;
        System.out.println("====================================================");
        System.out.println("      BANKING INFORMATION SYSTEM PROTOTYPE v1.0     ");
        System.out.println("====================================================");

        while (runtimeActive) {
            System.out.println("\n--- MAIN PORTAL ---");
            System.out.println("1. Register New Account");
            System.out.println("2. Secure User Login");
            System.out.println("3. Terminate Session");
            System.out.print("Select action (1-3): ");
            
            String mainChoice = scanner.nextLine().trim();
            switch (mainChoice) {
                case "1":
                    renderRegistrationForm();
                    break;
                case "2":
                    UserAccount userSession = renderLoginForm();
                    if (userSession != null) {
                        launchUserDashboard(userSession);
                    }
                    break;
                case "3":
                    runtimeActive = false;
                    System.out.println("\nSession safely closed. Prototype instance destroyed.");
                    break;
                default:
                    System.out.println("⚠️ Invalid entry. Please enter a valid number (1-3).");
            }
        }
        scanner.close();
    }

    private static void renderRegistrationForm() {
        System.out.println("\n--- FORM: USER REGISTRATION ---");
        System.out.print("Full Legal Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Physical Address: ");
        String address = scanner.nextLine().trim();
        System.out.print("Contact Number: ");
        String contact = scanner.nextLine().trim();
        System.out.print("Create Security Password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Initial Funding Allocation Amount: $");
        double initialDeposit = parseDoubleSafe();

        UserAccount newAcc = bank.registerUser(name, address, contact, password, initialDeposit);
        System.out.println("\n🎉 Registration Confirmed!");
        System.out.printf("   Assigned Account Key: %s (Write this down for login)\n", newAcc.getAccountNumber());
        System.out.printf("   Current Vault Opening Balance: $%.2f\n", newAcc.getBalance());
    }

    private static UserAccount renderLoginForm() {
        System.out.println("\n--- SECURE LOGIN ---");
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine().trim();
        System.out.print("Enter Security Password: ");
        String password = scanner.nextLine().trim();

        UserAccount authenticatedUser = bank.authenticate(accNum, password);
        if (authenticatedUser != null) {
            System.out.printf("\n🔓 Access Granted. Welcome back, %s.\n", authenticatedUser.getName());
            return authenticatedUser;
        } else {
            System.out.println("❌ Authentication Denied: Account identifier/Password mismatch.");
            return null;
        }
    }

    private static void launchUserDashboard(UserAccount session) {
        boolean sessionActive = true;
        while (sessionActive) {
            System.out.printf("\n--- DASHBOARD (%s) ---\n", session.getAccountNumber());
            System.out.println("1. View/Modify Profile Details");
            System.out.println("2. Process Cash Deposit");
            System.out.println("3. Request Cash Withdrawal");
            System.out.println("4. Execute Secure Fund Transfer");
            System.out.println("5. Print Full Account Statement");
            System.out.println("6. Terminate Dashboard Session (Logout)");
            System.out.print("Choose action (1-6): ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println("\n--- CURRENT PROFILE VIEW ---");
                    System.out.println("Name   : " + session.getName());
                    System.out.println("Address: " + session.getAddress());
                    System.out.println("Contact: " + session.getContactNumber());
                    System.out.print("\nDo you want to change these values? (y/n): ");
                    if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
                        System.out.print("Enter Updated Name: ");
                        String newName = scanner.nextLine().trim();
                        System.out.print("Enter Updated Address: ");
                        String newAddr = scanner.nextLine().trim();
                        System.out.print("Enter Updated Contact Number: ");
                        String newContact = scanner.nextLine().trim();
                        session.updateProfile(newName, newAddr, newContact);
                        System.out.println("✅ Profile successfully updated!");
                    }
                    break;

                case "2":
                    System.out.print("\nEnter Cash Amount to Deposit: $");
                    double depAmt = parseDoubleSafe();
                    if (session.deposit(depAmt)) {
                        System.out.printf("✅ Deposit Clear. Updated Vault Balance: $%.2f\n", session.getBalance());
                    } else {
                        System.out.println("❌ Transaction Aborted: Invalid processing amount value.");
                    }
                    break;

                case "3":
                    System.out.print("\nEnter Cash Amount to Withdraw: $");
                    double withAmt = parseDoubleSafe();
                    if (session.withdraw(withAmt)) {
                        System.out.printf("✅ Withdrawal Dispatched. Remaining Vault Balance: $%.2f\n", session.getBalance());
                    } else {
                        System.out.println("❌ Transaction Error: Insufficient available funds or invalid input value.");
                    }
                    break;

                case "4":
                    System.out.print("\nEnter Destination Target Account Code: ");
                    String destAcc = scanner.nextLine().trim();
                    System.out.print("Enter Transfer Ledger Amount: $");
                    double transferAmt = parseDoubleSafe();
                    bank.processTransfer(session, destAcc, transferAmt);
                    break;

                case "5":
                    session.printStatement();
                    break;

                case "6":
                    sessionActive = false;
                    System.out.println("🔒 Dashboard token cleared. Session securely terminated.");
                    break;

                default:
                    System.out.println("⚠️ Invalid selection. Please entry numbers from 1 to 6.");
            }
        }
    }

    private static double parseDoubleSafe() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("⚠️ Non-numeric format found. Please try entering a clean dollar value amount: $");
            }
        }
    }
}