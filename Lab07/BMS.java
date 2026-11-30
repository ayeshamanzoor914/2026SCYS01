import java.util.ArrayList;

// PERSON CLASS
class Person {

    private String name;
    private String CNIC;
    private String phoneNo;

    public Person(String name, String CNIC, String phoneNo) {
        this.name = name;
        this.CNIC = CNIC;
        this.phoneNo = phoneNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCNIC() {
        return CNIC;
    }

    public void setCNIC(String CNIC) {
        this.CNIC = CNIC;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    @Override
    public String toString() {
        return "Name: " + name +
                "\nCNIC: " + CNIC +
                "\nPhone: " + phoneNo;
    }
}


// ACCOUNT CLASS
class Account {

    private String number;
    private float amount;
    private Client ACholder;
    private static int count = 0;

    public Account(float amount, Client ACholder) {
        count++;
        this.number = "A" + count;
        this.amount = amount;
        this.ACholder = ACholder;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public float getAmount() {
        return amount;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public Client getACholder() {
        return ACholder;
    }

    public void setACholder(Client ACholder) {
        this.ACholder = ACholder;
    }

    public static int getCount() {
        return count;
    }

    public float withdraw(float amount) {
        if (amount > 0 && amount <= this.amount) {
            this.amount -= amount;
        }
        return this.amount;
    }

    public float deposit(float amount) {
        if (amount > 0) {
            this.amount += amount;
        }
        return this.amount;
    }

    @Override
    public String toString() {
        return "\nAccount Number: " + number +
                "\nAmount: " + amount +
                "\nAccount Holder: " + ACholder.getPersonDetails().getName();
    }
}


// CLIENT CLASS
class Client {

    private String Id;
    private Person PersonDetails;
    private ArrayList<Account> AcList;

    private static int count = 0;

    public Client(Person PersonDetails) {
        count++;
        this.Id = "C" + count;
        this.PersonDetails = PersonDetails;
        AcList = new ArrayList<>();
    }

    public String getId() {
        return Id;
    }

    public void setId(String Id) {
        this.Id = Id;
    }

    public Person getPersonDetails() {
        return PersonDetails;
    }

    public void setPersonDetails(Person PersonDetails) {
        this.PersonDetails = PersonDetails;
    }

    public ArrayList<Account> getAcList() {
        return AcList;
    }

    public void setAcList(ArrayList<Account> AcList) {
        this.AcList = AcList;
    }

    public static int getCount() {
        return count;
    }

    public float totalAmount() {
        float total = 0;

        for (Account a : AcList) {
            total += a.getAmount();
        }

        return total;
    }

    public float withdraw(float amount, String accNo) {

        for (Account a : AcList) {
            if (a.getNumber().equals(accNo)) {
                return a.withdraw(amount);
            }
        }

        return -1;
    }

    public float deposit(float amount, String accNo) {

        for (Account a : AcList) {
            if (a.getNumber().equals(accNo)) {
                return a.deposit(amount);
            }
        }

        return -1;
    }

    public void addAccount(Account a) {
        if (a != null && !AcList.contains(a)) {
            AcList.add(a);
        }
    }

    @Override
    public String toString() {

        String result = "\nClient ID: " + Id +
                "\n" + PersonDetails +
                "\nAccount Details:";

        for (Account a : AcList) {
            result += a.toString();
        }

        return result;
    }
}


// BANK CLASS
class Bank {

    private String name;
    private ArrayList<Client> ClList;
    private ArrayList<Account> AcList;

    public Bank(String name) {
        this.name = name;
        ClList = new ArrayList<>();
        AcList = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Client> getClList() {
        return ClList;
    }

    public void setClList(ArrayList<Client> ClList) {
        this.ClList = ClList;
    }

    public ArrayList<Account> getAcList() {
        return AcList;
    }

    public void setAcList(ArrayList<Account> AcList) {
        this.AcList = AcList;
    }

    public Client addClient(Person p) {

        Client c = new Client(p);
        ClList.add(c);

        return c;
    }

    public Account addAccount(String id, float amount, Client c) {

        if (!ClList.contains(c)) {
            return null;
        }

        Account a = new Account(amount, c);

        a.setNumber(id);

        AcList.add(a);
        c.addAccount(a);

        return a;
    }

    public Account searchAccount(String id) {

        for (Account a : AcList) {
            if (a.getNumber().equals(id)) {
                return a;
            }
        }

        return null;
    }

    public boolean removeClient(String id) {

        for (Client c : ClList) {

            if (c.getId().equals(id)) {

                ArrayList<Account> accounts = c.getAcList();

                AcList.removeAll(accounts);

                accounts.clear();

                ClList.remove(c);

                return true;
            }
        }

        return false;
    }

    public float totalAmount() {

        float total = 0;

        for (Account a : AcList) {
            total += a.getAmount();
        }

        return total;
    }

    public Client searchCustomerDetail(String CNIC) {

        for (Client c : ClList) {

            if (c.getPersonDetails().getCNIC().equals(CNIC)) {
                return c;
            }
        }

        return null;
    }

    @Override
    public String toString() {

        return "\nBank Name: " + name +
                "\nClients: " + ClList +
                "\nAccounts: " + AcList;
    }
}


// MAIN CLASS
public class BMS {

    public static void main(String[] args) {

        Bank bank = new Bank("HBL");

        Person p1 = new Person("Ali", "35201-1234567-1", "03001234567");
        Person p2 = new Person("Ahmed", "35202-7654321-2", "03111234567");

        Client c1 = bank.addClient(p1);
        Client c2 = bank.addClient(p2);

        Account a1 = bank.addAccount("A101", 50000, c1);
        Account a2 = bank.addAccount("A102", 30000, c1);
        Account a3 = bank.addAccount("A103", 70000, c2);

        System.out.println("BANK DETAILS");
        System.out.println(bank);

        System.out.println("\nCLIENT TOTAL AMOUNT");
        System.out.println(c1.totalAmount());

        System.out.println("\nBANK TOTAL AMOUNT");
        System.out.println(bank.totalAmount());

        System.out.println("\nDEPOSIT");
        System.out.println(c1.deposit(5000, "A101"));

        System.out.println("\nWITHDRAW");
        System.out.println(c1.withdraw(10000, "A102"));

        System.out.println("\nSEARCH ACCOUNT");
        System.out.println(bank.searchAccount("A101"));

        System.out.println("\nSEARCH CLIENT BY CNIC");
        System.out.println(bank.searchCustomerDetail("35201-1234567-1"));

        System.out.println("\nREMOVE CLIENT");
        System.out.println(bank.removeClient(c1.getId()));

        System.out.println("\nUPDATED BANK DETAILS");
        System.out.println(bank);

        System.out.println("\nCLIENT 2 STILL EXISTS");
        System.out.println(c2);
    }
}