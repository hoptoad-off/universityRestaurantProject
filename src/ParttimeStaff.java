abstract class ParttimeStaff extends Person{
    byte workingHours;

    void signContract(String firstName, boolean status)
    {
        System.out.println("Dear "+firstName+"  "+lastName+" Your Contract is extended");
    }
    void signContract(int firstName, boolean status)
    {
        System.out.println("Dear "+firstName+"  "+lastName+" Your Contract is extended");
    }

    @Override
    float paySalary(float basicSalary, int noOfDays) {
        return 2;

    }
}
