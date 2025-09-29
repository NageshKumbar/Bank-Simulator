import java.util.Scanner;

public class BankAccountSimulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Bank bank = new Bank("MyBank");
        
        System.out.println("   WELCOME TO BANK ACCOUNT SIMULATOR   ");
        
        boolean running = true;
        
        while (running) {
            System.out.println("\n         MAIN MENU         ");
            System.out.println(" 1. Create Account           ");
            System.out.println(" 2. Deposit Money            ");
            System.out.println(" 3. Withdraw Money           ");
            System.out.println(" 4. Check Balance            ");
            System.out.println(" 5. View Transaction History ");
            System.out.println(" 6. View All Accounts        ");
            System.out.println(" 7. Exit                     ");
            System.out.println("-----------------------------");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); 
            
            switch (choice) {
                case 1:
                    System.out.print("\nEnter Account Number: ");
                    String accNum = scanner.nextLine();
                    System.out.print("Enter Account Holder Name: ");
                    String accHolder = scanner.nextLine();
                    System.out.print("Enter Initial Deposit Amount: $");
                    double initialDeposit = scanner.nextDouble();
                    bank.createAccount(accNum, accHolder, initialDeposit);
                    break;
                    
                case 2:
                    System.out.print("\nEnter Account Number: ");
                    String depositAccNum = scanner.nextLine();
                    Account depositAcc = bank.getAccount(depositAccNum);
                    if (depositAcc != null) {
                        System.out.print("Enter deposit amount: $");
                        double depositAmount = scanner.nextDouble();
                        depositAcc.deposit(depositAmount);
                    } else {
                        System.out.println("Error: Account not found.");
                    }
                    break;
                    
                case 3:
                    System.out.print("\nEnter Account Number: ");
                    String withdrawAccNum = scanner.nextLine();
                    Account withdrawAcc = bank.getAccount(withdrawAccNum);
                    if (withdrawAcc != null) {
                        System.out.print("Enter withdrawal amount: $");
                        double withdrawAmount = scanner.nextDouble();
                        withdrawAcc.withdraw(withdrawAmount);
                    } else {
                        System.out.println("Error: Account not found.");
                    }
                    break;
                    
                case 4:
                    System.out.print("\nEnter Account Number: ");
                    String balanceAccNum = scanner.nextLine();
                    Account balanceAcc = bank.getAccount(balanceAccNum);
                    if (balanceAcc != null) {
                        balanceAcc.displayAccountInfo();
                    } else {
                        System.out.println("Error: Account not found.");
                    }
                    break;
                    
                case 5:
                    System.out.print("\nEnter Account Number: ");
                    String historyAccNum = scanner.nextLine();
                    Account historyAcc = bank.getAccount(historyAccNum);
                    if (historyAcc != null) {
                        historyAcc.displayTransactionHistory();
                    } else {
                        System.out.println("Error: Account not found.");
                    }
                    break;
                    
                case 6:
                    bank.displayAllAccounts();
                    break;
                    
                case 7:
                    System.out.println("\nThank you for using Bank Account Simulator!");
                    running = false;
                    break;
                    
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
}