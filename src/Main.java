import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try{
            File file = new File("menu.txt");

            FileWriter writeIn = new FileWriter(file);
            writeIn.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        finally{

        }

        Order order = new Order();

        Scanner scanner = new Scanner(System.in);

        try{

        System.out.println("Quantity of purchases:");
        int purchases = scanner.nextInt();
        System.out.println("Quantity of months:");
        int monthsNo = scanner.nextInt();
            order.avgPerMonth(purchases,monthsNo);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}