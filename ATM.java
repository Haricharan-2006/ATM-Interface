import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
class Bank
{
    private String cardNumber,firstName,lastName,PIN;
    private static Bank accounts[] = new Bank[100];
    private double balance;
    private ArrayList<String> transactionRecord = new ArrayList<>();
    //constructors
    public Bank(){}
    public Bank(String cardNumber,String firstName,String lastName,String PIN,double balance)
    {
        this.cardNumber = cardNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.PIN = PIN;
        this.balance = balance;
    }
    
    //property methods
    public String getCardNumber()
    {
        return cardNumber;
    }
    public double getBalance()
    {
        return balance;
    }
    public String getName()
    {
        return firstName+" "+lastName;
    }
    public ArrayList<String> getMiniStatement()
    {
        return transactionRecord;
    }



    public void setName(String firstName,String lastName)
    {
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public void setPIN(String PIN)
    {
        this.PIN = PIN;
    }
    public void setBalance(double balance)
    {
        this.balance = balance;
    }
    public void addTransaction(String transaction) {
        this.transactionRecord.add(transaction);
    }
    public void createAccounts()
    {
        String filePath = "D:\\Technical folder\\Java Projects\\ATM Interface\\ATM\\src\\AccountHolders.csv";
        String line;
        int i = 0;
        try(BufferedReader br = new BufferedReader(new FileReader(filePath)))
        {
            br.readLine();
            while((line = br.readLine())!= null && i < 100)
            {
                String[] data = line.split(",");
                accounts[i] = new Bank(data[0],data[1],data[2],data[3],Double.parseDouble(data[4]));
                i++;
            }
            br.close();
        }
        catch(IOException e)
        {
            System.out.println("IO exception occured");
        }
    }
    public Bank isUser(String userCardNumber)
    {
        if(userCardNumber.length() == 6)
        {
        for(int i = 0; i < 100; i++)
        {
            if(accounts[i].getCardNumber().equals(userCardNumber))
            {
            return accounts[i];
            }
        }
    }
        return null;
    }
    public boolean authenticateUser(String userPIN)
    {
        if(this.PIN.equals(userPIN))
        {
            return true;
        }
        return false;
    }
    public String toString()
    {
        return "Welcome Mr./Mrs. "+firstName+" "+lastName;
    }
    

}

public class ATM extends Bank
{
    

    public void displayMessage()
    {
        System.out.println("Select A transaction ");
        System.out.println("");
        System.out.println("1.Deposit.");
        System.out.println("2.Withdrawl.");
        System.out.println("3.PIN Change.");
        System.out.println("4.Mini Statement.");
        System.out.println("5.Balance Enquiry.");
        System.out.println("6.Menu Display.");
    }
    public static void main(String[] args)
    {
        //creating Accounts
        ATM user = new ATM();
        user.createAccounts();
        
        byte selection;
        boolean flag = true;
        double amount;
        //Taking the card number and pin
        String cardNumber,PIN;
        Scanner s = new Scanner(System.in);
        System.out.println("Welcome! Please Enter the 6-digit ATM card Number : ");
        cardNumber = s.nextLine();
        Bank AccountHolder = user.isUser(cardNumber);
        if(AccountHolder != null)
        {
            System.out.println(AccountHolder);
        }
        else
        {
            System.out.println("You don't have an account.Create a bank account.");
            System.exit(0);
        }
        System.out.println("Enter your 4 - digit PIN number : ");
        int i;
        for(i = 0; i < 3; i++)
        {
            PIN = s.nextLine();
            if(AccountHolder.authenticateUser(PIN))
            {
                user.displayMessage();
                break;
            }
            else
            {
                System.out.println("You have entered a wrong PIN.Try Again.");
            }
        }
        if(i == 3)
        {
            System.out.println("You enter the wrong PIN for 3 times. So your ATM card is blocked for 24-Hours");
            System.exit(0);
        }
        do
        {
        System.out.print("Select a transaction(1-6): ");
        selection = s.nextByte();
        switch(selection)
        {
            case 1 :System.out.print("Enter the amount to be deposit: ");
                    amount = s.nextDouble();
                    AccountHolder.setBalance(AccountHolder.getBalance()+amount);
                    System.out.println("Amount is Deposited Successfully.");
                    AccountHolder.addTransaction("Deposit : "+amount);
                    break;
            case 2 :System.out.println("Enter the amount for the withdrawl: ");
                    amount = s.nextDouble();
                    if(amount > AccountHolder.getBalance())
                    {
                        System.out.println("Entered amount is greater than balance amount.");
                    }
                    else
                    {
                        AccountHolder.setBalance(AccountHolder.getBalance()-amount);
                        AccountHolder.addTransaction("Withdrawl : "+amount);
                        System.out.println("Withdrawl Successful.");
                    }
                    break;
            case 3 : System.out.println("Enter the Old PIN : ");
                    PIN = s.next();
                    if(AccountHolder.authenticateUser(PIN))
                    {
                    System.out.println("Enter the New PIN: ");
                    PIN = s.next();
                    AccountHolder.setPIN(PIN);
                    System.out.println("PIN was changed Successfully.");
                    }
                    else
                    {
                        System.out.println("You entered a wrong PIN.");
                    }
                    break;
            case 4 :AccountHolder.addTransaction("Total Balance : "+AccountHolder.getBalance());
                    for(String x : AccountHolder.getMiniStatement())
                    {
                        System.out.println(x);
                    }
                    break;
            case 5 : System.out.println("Balance in the account is: "+AccountHolder.getBalance());
                    break;
            case 6 :
                    user.displayMessage();
                    break;
            default : System.out.println("Option Not Available.");
        }
        System.out.println("Want to do any other transactions? (Y/N) :");
        if(s.next().charAt(0) != 'y')
        {
            flag = false;
        }
    }while(flag);

        System.out.println("Want to display the balance on the Screen.(Y/N): \n");
        if(s.next().charAt(0) == 'y')
        {
            System.out.println("Balance : "+AccountHolder.getBalance());
        }
        System.out.println("THANK YOU!!!");
        s.close();
        System.exit(0);
    }
}