public class Menu {
    void showMenu(){
        System.out.println("1.Coffee");
        System.out.println("2.Meal");
        System.out.println("1.Dessert");
    }

    void showMenu(String name){
        System.out.println(name);
        System.out.println("1.Coffee");
        System.out.println("2.Meal");
        System.out.println("1.Dessert");
    }

    void showMenu(boolean isVegan){
        if(isVegan) System.out.println("Vegan menu");
        System.out.println("1.Coffee");
        System.out.println("2.Tomato");
        System.out.println("3.Peper");
    }
}
