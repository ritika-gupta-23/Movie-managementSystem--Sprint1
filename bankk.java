import java.util.*;

//@SuppressWarnings("serial")
// Custom Exception
class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) {
        super(msg);
    }
}

// Parent Class
abstract class Account {
    int accNo;
    String name;
    double balance;
    ArrayList<String> history = new ArrayList<>();

    Account(int no, String n, double b) {
        accNo = no;
        name = n;
        balance = b;
        history.add("Account opened: Rs." + b);
    }

    void deposit(double amt) {
        if (amt <= 0)
            throw new IllegalArgumentException("Invalid amount");

        balance += amt;
        history.add("Deposited: Rs." + amt);
    }

    abstract void withdraw(double amt)
        throws InsufficientFundsException;
}

// Savings Account
class SavingsAccount extends Account {
    SavingsAccount(int no, String n, double b) {
        super(no, n, b);
    }

    void withdraw(double amt) throws InsufficientFundsException {
        if (amt <= 0)
            throw new IllegalArgumentException("Invalid amount");

        if (balance - amt < 500)
            throw new InsufficientFundsException("Minimum balance Rs.500 required");

        balance -= amt;
        history.add("Withdrawn: Rs." + amt);
    }
}

// Current Account
class CurrentAccount extends Account {
    CurrentAccount(int no, String n, double b) {
        super(no, n, b);
    }

    void withdraw(double amt) throws InsufficientFundsException {
        if (amt <= 0)
            throw new IllegalArgumentException("Invalid amount");

        if (balance - amt < -5000)
            throw new InsufficientFundsException("Overdraft limit exceeded");

        balance -= amt;
        history.add("Withdrawn: Rs." + amt);
    }
}

// Bank Class
class Bank {
    HashMap<Integer, Account> accounts = new HashMap<>();
    int nextNo = 1001;

    Account create(String name, double bal, int type) {
        if (bal < 0 || (type == 1 && bal < 500))
            throw new IllegalArgumentException("Invalid opening balance");

        Account a = (type == 1)
            ? new SavingsAccount(nextNo, name, bal)
            : new CurrentAccount(nextNo, name, bal);

        accounts.put(nextNo++, a);
        return a;
    }

    Account find(int no) {
        if (!accounts.containsKey(no))
            throw new NoSuchElementException("Account not found");

        return accounts.get(no);
    }

    void transfer(int from, int to, double amt)
        throws InsufficientFundsException {

        Account a = find(from);
        Account b = find(to);

        a.withdraw(amt);
        b.deposit(amt);
    }
}

// Main Class
public class bankk {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Bank bank = new Bank();
        int choice = 0;

        while (choice != 9) {
            System.out.println("\n===== BANK MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Check Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. View All Accounts");
            System.out.println("8. Close Account");
            System.out.println("9. Exit");

            try {
                System.out.print("Enter choice: ");
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {
                    case 1:
                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Opening balance: ");
                        double bal = Double.parseDouble(sc.nextLine());

                        System.out.print("1. Savings  2. Current: ");
                        int type = Integer.parseInt(sc.nextLine());

                        if (type != 1 && type != 2)
                            throw new IllegalArgumentException("Invalid account type");

                        Account a = bank.create(name, bal, type);
                        System.out.println("Account created! Number: " + a.accNo);
                        break;

                    case 2:
                        System.out.print("Account number: ");
                        Account d = bank.find(Integer.parseInt(sc.nextLine()));

                        System.out.print("Amount: ");
                        d.deposit(Double.parseDouble(sc.nextLine()));

                        System.out.println("Deposit successful. Balance: " + d.balance);
                        break;

                    case 3:
                        System.out.print("Account number: ");
                        Account w = bank.find(Integer.parseInt(sc.nextLine()));

                        System.out.print("Amount: ");
                        w.withdraw(Double.parseDouble(sc.nextLine()));

                        System.out.println("Withdrawal successful. Balance: " + w.balance);
                        break;

                    case 4:
                        System.out.print("From account: ");
                        int from = Integer.parseInt(sc.nextLine());

                        System.out.print("To account: ");
                        int to = Integer.parseInt(sc.nextLine());

                        System.out.print("Amount: ");
                        bank.transfer(from, to,
                            Double.parseDouble(sc.nextLine()));

                        System.out.println("Transfer successful");
                        break;

                    case 5:
                        System.out.print("Account number: ");
                        System.out.println("Balance: Rs." +
                            bank.find(Integer.parseInt(sc.nextLine())).balance);
                        break;

                    case 6:
                        System.out.print("Account number: ");
                        bank.find(Integer.parseInt(sc.nextLine()))
                            .history.forEach(System.out::println);
                        break;

                    case 7:
                        for (Account x : bank.accounts.values())
                            System.out.println(x.accNo + " " + x.name + " Rs." + x.balance);
                        break;

                    case 8:
                        System.out.print("Account number: ");
                        int no = Integer.parseInt(sc.nextLine());

                        if (bank.accounts.remove(no) != null)
                            System.out.println("Account closed");
                        else
                            System.out.println("Account not found");
                        break;

                    case 9:
                        System.out.println("Thank you for banking with us!");
                        break;

                    default:
                        System.out.println("Invalid choice");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}