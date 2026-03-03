import java.util.Scanner;
public class Order extends Menu implements Bill{
    void makeOrder()
    {
        byte quantity;
        float price;

        Scanner s=new Scanner(System.in);

        System.out.print("Please enter the number of order");
        quantity=s.nextByte();
        System.out.println();

        System.out.print("Please enter the price");
        price=s.nextFloat();
        System.out.println();


    }

    public void bake(int quantity, String breadType){
        System.out.println("quantity is: "+quantity+" and the bread type is: "+breadType);

    }

    @Override
    public String checkStatus(boolean status) {
        Menu menu =  new Menu();

        return status ? "Bill is issued" : "Bill is not issued"; //wwqr eewr qwer
    }
}