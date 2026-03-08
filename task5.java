package lab05;

class Account {
    int accountNumber;
    double balance;
    static int totalAccounts = 0;
    static double totalBankBalance = 0;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        totalAccounts++;
        totalBankBalance += balance;
        }
        static void showBankSummary() {
            System.out.println("\nBank Summary");
            System.out.println("Total Accounts: " + totalAccounts);
            System.out.println("Total Bank Balance: " + totalBankBalance);
        }
    }
    public class task5 {
        public static void main(String[] args) {

            Account a1 = new Account(101, 5000);
            Account a2 = new Account(102, 7000);
            Account a3 = new Account(103, 3000);
            Account.showBankSummary();
        }
    }
