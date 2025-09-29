import java.util.HashMap;
import java.util.Map;

class Bank {
    private String bankName;
    private Map<String, Account> accounts;
    
    public Bank(String bankName) {
        this.bankName = bankName;
        this.accounts = new HashMap<>();
    }
    
    public Account createAccount(String accountNumber, String accountHolder, double initialDeposit) {
        if (accounts.containsKey(accountNumber)) {
            System.out.println("Error: Account number already exists.");
            return null;
        }
        
        Account newAccount = new Account(accountNumber, accountHolder, initialDeposit);
        accounts.put(accountNumber, newAccount);
        System.out.println("\n✓ Account created successfully!");
        newAccount.displayAccountInfo();
        return newAccount;
    }
    
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    public void displayAllAccounts() {
        System.out.println("\n========== ALL ACCOUNTS IN " + bankName + " ==========");
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the bank.");
        } else {
            for (Account account : accounts.values()) {
                System.out.printf("%s - %s: $%.2f\n", 
                    account.getAccountNumber(), 
                    account.getAccountHolder(), 
                    account.getBalance());
            }
        }
        System.out.println("=============================================\n");
    }
}