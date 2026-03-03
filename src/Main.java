public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();

        menu.showMenu();

        /*
        ParttimeStaff pt=new ParttimeStaff();
        String firstName="shirin";
        pt.signContract(firstName,true);
        System.out.println(pt.paySalary(200.5f,10));
       */
        Order o=new Order();
        o.makeOrder();
        o.bake(10,"Turkish");
        //o.calculatePrice();
    }
}