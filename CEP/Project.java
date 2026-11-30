//import java.util.Scanner;
class customer{
    int  customer_ID;

    public customer(int customer_ID, String name) {
        this.customer_ID = customer_ID;
        this.name = name;}
        void displaydetails(){
            System.out.println(customer_ID);
            System.out.println(name);
        }


    String name;
}
class Product{
    int Product_id;

    public Product(int product_id, String product_name, int quantity, int price) {
        Product_id = product_id;
        Product_name = product_name;
        this.quantity = quantity;
        this.price = price;
    }

    String  Product_name;
    int  quantity;
    int price;
    void displayProducts(){
        System.out.println("Product_id:"+Product_id);
        System.out.println("Product_name:"+Product_name);
        System.out.println("Available Quantity:"+quantity);
        System.out.println("per item price:"+price);
    }

}

public class Project{
    public static void main(String[] args) {
        customer c=new customer(12,"Ayesha");
       Product p=new Product(01,"juices",20,100);
//        Product p2=new Product(02,"Snacks",10,100);
              c.displaydetails();
       p.displayProducts();}}
//        p.displayProducts();
//        p2.displayProducts();
//       Scanner sc=new Scanner(System.in);
//        System.out.println("Enter product_id:");
//       sc.nextInt();
//        Scanner a=new Scanner(System.in);
//        System.out.println("Enter product_name:");
//        a.nextLine();
//       Scanner q=new Scanner(System.in);
//        System.out.println("Enter Quatity:");
//        int b=sc.nextInt();
//        c.displaydetails();
//        System.out.println("Total price:"+b*100);
//    }
//}

