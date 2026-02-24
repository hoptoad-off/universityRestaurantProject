public class Person {
    String firstName;
    String lastName="Noekhah";
    byte age;
    String position = "Manager";
    float basicSalary;

    float paySalary(float basicSalary, int noOfDays)
    {
        return basicSalary*noOfDays;
    }
}
