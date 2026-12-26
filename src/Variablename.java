public class Variablename{
    public static void main(String[] args){
        int  amount = 1100;
        int Amount = 2000;
        // both are different in java, as variable names are case-sensitive
        System.out.println("amount: " + amount);
        System.out.println("Amount: " + Amount);
        System.out.println("*********************************************");

        // We can use letters, numbers, underscore and $ sign, while naming variables
        // Cannot use Java keywords as variable names like class, static, void etc....
        // my_name = Snake Case, myName = Camel Case(Suggested)
        // Should use meaningful names while naming variables

        String myName = "Jaskirat Chawla";
        int annual_salary = 6000000;
        int Age$ = 24;
        System.out.println("Name: " + myName);
        System.out.println("Salary: " + annual_salary);
        System.out.println("Age: " + Age$);



    }
}