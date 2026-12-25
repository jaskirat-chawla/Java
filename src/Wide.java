public class Wide {
    public static void main(String[] args) {

        int a = 10; //4 bytes
        long b = a; // 8 bytes, so that long can keep the value of int bcz its size is big
        float c = a; // 4 bytes, int and float are of same size so that it can keep int value
        double d = c; // 8 bytes, bigger than float
        System.out.println("int: " + a);
        System.out.println("long: " + b);
        System.out.println("float: " + c);
        System.out.println("double: " + d);

        float f = 123.786f;
        int g = (int) f;
        System.out.println("float value in int by typecast: " + g);

        // Implicit or Widening Conversion
        byte byteValue = 20;
        short shortValue = byteValue;
        int intValue = shortValue;
        long longValue = intValue;
        float floatValue = longValue;
        double doubleValue = floatValue;

        System.out.println("Byte: " + byteValue);
        System.out.println("Short: " + shortValue);
        System.out.println("Int: " + intValue);
        System.out.println("Long: " + longValue);
        System.out.println("Float: " + floatValue);
        System.out.println("Double: " + doubleValue);

        char charValue = 'A';
        int intValueChar = charValue; // Widening conversion from char to int
        float floatValueChar = charValue;

        System.out.println("char: " + charValue);
        System.out.println("int: " + intValueChar);
        System.out.println("float: " + floatValueChar);

        // Narrowing Conversion
        double doubleValue1 = 123.868;
        float floatValue1 = (float) doubleValue1;
        long longValue1 = (long) floatValue1;
        int intValue1 = (int) longValue1;

        System.out.println("Double: " + doubleValue1);
        System.out.println("Float: " + floatValue1);
        System.out.println("long: " + longValue1);
        System.out.println("int: " + intValue1);

        long k = Long.MAX_VALUE;
        int l = (int) k;

        System.out.println("Long Max Value: " + k);
        System.out.println("Long in Integer: " + l);

        System.out.println(Integer.toBinaryString(23346));
        System.out.println(Integer.toBinaryString(-1)); // 4 bytes, 32 bits
        System.out.println(Long.toBinaryString(Long.MAX_VALUE)); //8 bytes, 64 bites
    }
}