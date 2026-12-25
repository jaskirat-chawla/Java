public class Variables{
    public static void main(String[] args) {
        //Integral Numbers
        //byte
        byte age1 = 20;
        //short
        short age2 = -20;
        //int
        int age3 = 20;
        //long
        long age4 = 25348745343740l;
        System.out.println("Byte Range: ");
        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.MAX_VALUE);

        System.out.println("Short Range: ");
        System.out.println(Short.MIN_VALUE);
        System.out.println(Short.MAX_VALUE);

        System.out.println("Integer Range: ");
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.MAX_VALUE);

        System.out.println("Long Range: ");
        System.out.println(Long.MIN_VALUE);
        System.out.println(Long.MAX_VALUE);

        System.out.println(age4);

        // Decimal Numbers
        // Float
        // Double
        float my_salary = 2000.122431432f;
        double your_salary = 2000.1223241432231;

        System.out.println("Float mySalary: ");
        System.out.println(my_salary);

        System.out.println("Long yourSalary: ");
        System.out.println(your_salary);

        // Reassigning the salary value
        float my_salary1 = 1055555555555555.111111222222222f;
        double your_salary1 = 1055555555555555.111111122222222;

        System.out.println("Printing Re-assigned Salaries: ");

        System.out.println("mySalary: ");
        System.out.println(my_salary1);

        System.out.println("yourSalary: ");
        System.out.println(your_salary1);

        // float Range
        float floatMin = Float.MIN_VALUE;
        float floatMax = Float.MAX_VALUE;

        System.out.println("Float Minimum Value: " + floatMin);
        System.out.println("Float Maximum Value: " + floatMax);

        // double range
        double doubleMin = Double.MIN_VALUE;
        double doubleMax = Double.MAX_VALUE;

        System.out.println("Double Minimum Value: " + doubleMin);
        System.out.println("Double Maximum Value: " + doubleMax);

        // characters
        // char: stores single characters, symbols or numbers
        char myCharacter = 'J';
        char initial = '8';
        char dollar = '$';
        System.out.println("Char Values :");
        System.out.println("myCharacter:" + myCharacter);
        System.out.println("Initial: " + initial);
        System.out.println("Dollar: " + dollar);

        // Type casting
        System.out.println("myCharacter actual stored Value: " + (int) myCharacter);

        // Character range
        System.out.println("Character Minimum Value: " + Character.MIN_VALUE);
        System.out.println("Character Maximum Value: " + Character.MAX_VALUE);

        System.out.println("Showing some characters, to understand them we convert them into integers by using type casting");
        System.out.println((int) Character.MIN_VALUE);
        System.out.println((int) Character.MAX_VALUE);

        char heartSymbol = 10084; //integer
        char hindiCharacter = 2309; //integer
        char heart = '\u2764'; // Unicode Representation
        char rightSymbol = '\u27A4'; // hexadecimal
        char random = 65535;
        System.out.println("Heart Symbol: " + heartSymbol);
        System.out.println("Hindi Character: " + hindiCharacter);
        System.out.println("Heart: " + heart);
        System.out.println("Right Symbol: " + rightSymbol);
        System.out.println("random: " + random);
// From 0-127 we can say that ASCII Values
        for (int i = 0; i < 128; i++) {
            System.out.println("ASCII values 0-127: " + (char) i);

        }
        //Booleans
        boolean isEligible = true;
        System.out.println("Boolean: " + isEligible);
        boolean isEligible1 = false;
        System.out.println("Boolean: " + isEligible1);

    }
}

