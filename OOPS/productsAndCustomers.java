package OOPS;

class Product {
    private String itemNo;
    private String name;
    private double price;
    private short qty;

    public String getItemNo() {
        return itemNo;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    public short getQty() { // Corrected to lowercase 'short'
        return qty;
    }

    public void setPrice(double price) {
        this.price = price;
    }
    public void setQty(short qty) {
        this.qty = qty;
    }

    // Constructors
    public Product(String itemNo, String name, double price, short qty) {
        this.itemNo = itemNo;
        this.name = name;
        setPrice(price);
        setQty(qty);
    }

    public Product(double price, short qty) {
        setPrice(price);
        setQty(qty);
    }

    public Product(short qty) {
        setQty(qty);
    }

    public Product(double price) {
        setPrice(price);
    }

    public void display() {
        System.out.println(itemNo + " : " + name + ": " + price + ": " + qty);
    }
}
class Customer
{
    private String custId;
    private String name;
    private String address;
    private String phno;

    public Customer(String custId,String name)
    {
        this.custId=custId;
        this.address=name;
    }
    public Customer(String custId,String name,String address,String phno)
    {
        this.custId=custId;
        this.name=name;
        setAddress(address);
        setPhno(phno);
    }

    public String getCustId(){return custId;}
    public String getName(){return name;}
    public String getAddress(){return address;}
    public String getPhno(){return phno;}

    public void setAddress(String address)
    {
        this.address=address;
    }
    public void setPhno(String phno)
    {
        this.phno=phno;
    }
    public void display()
    {
        System.out.println(custId +": "+name+": "+address+":" +phno);
    }
}

public class productsAndCustomers {
    public static void main(String[] args) {
        Product p = new Product("A123", "vimal", 120, (short) 2); // Explicit casting to short
        p.display();
        Customer c=new Customer("A123","lokesh","kanigiri","9346154313");
        c.display();

    }
}
