import java.util.Scanner;

public class NewClass {
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);

        System.out.println("Enter float ");
        float myfloat = input.nextFloat();
        System.out.println("float entered=" + myfloat);

        System.out.println("Enter double ");
        double mydouble = input.nextDouble();
        System.out.println("double entered=" + mydouble);

        System.out.println("Enter text: ");
        String mytext = input.next();
        System.out.println("text entered=" + mytext);

        System.out.println("Enter an integer: ");
        int number = input.nextInt();
        System.out.println("integer entered=" + number);

        input.close();
    }
}