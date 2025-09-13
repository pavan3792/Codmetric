import java.util.ArrayList;
import java.util.Scanner;

class BankAccount 
{
    private String accountHolderName;
    private double balance;

    public BankAccount(String name, double initialBalance) {
        this.accountHolderName = name;
        this.balance = initialBalance;
    }

    public void deposit(double amount) 
{
        if (amount > 0) 
	{
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }

    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) 
	{
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else 
	{
            System.out.println("Invalid withdrawal amount or insufficient balance!");
        }
    }

    public void checkBalance() 
    {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Current Balance: " + balance);
    }

    public String getName() 
    {
        return accountHolderName;
    }
}

public class BasicBankingSystem 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        ArrayList<BankAccount> accounts = new ArrayList<>();

        while (true) 
          {
            System.out.println("\n1. Create Account\n2. Select Account\n3. Exit");
            int choice = sc.nextInt();

            switch (choice) 
             {
                case 1:
                    System.out.print("Enter account holder name: ");
                    String name = sc.next();
                    System.out.print("Enter initial balance: ");
                    double balance = sc.nextDouble();
                    accounts.add(new BankAccount(name, balance));
                    System.out.println("Account created successfully!");
                    break;

                case 2:
                    if (accounts.isEmpty()) 
                      {
                        System.out.println("No accounts available!");
                        break;
                    }
                    System.out.println("Available accounts:");
                    for (int i = 0; i < accounts.size(); i++) 
                     {
                        System.out.println((i + 1) + ". " + accounts.get(i).getName());
                    }
                    System.out.print("Select account: ");
                    int accIndex = sc.nextInt() - 1;
                    if (accIndex >= 0 && accIndex < accounts.size()) 
                     {
                        BankAccount selectedAccount = accounts.get(accIndex);
                        int option;
                        do 
                         {
                            System.out.println("\n1. Deposit\n2. Withdraw\n3. Check Balance\n4. Back");
                            option = sc.nextInt();
                            switch (option) 
                             {
                                case 1:
                                    System.out.print("Enter deposit amount: ");
                                    selectedAccount.deposit(sc.nextDouble());
                                    break;
                                case 2:
                                    System.out.print("Enter withdrawal amount: ");
                                    selectedAccount.withdraw(sc.nextDouble());
                                    break;
                                case 3:
                                    selectedAccount.checkBalance();
                                    break;
                            }
                        } while (option != 4);
                    } else 
                     {
                        System.out.println("Invalid account selection!");
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}