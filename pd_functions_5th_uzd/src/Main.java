import java.util.Scanner;


public class Main {

    static int userInput() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ievadiet skaitli");
        int input = sc.nextInt();

        return input;
    }

    static void kvadrats(int x) {
        System.out.println("Skaitlis " + x + " kvadrātā" + " ir " + x * x);
    }


    static void symbolNumber(int x) {
        int num = 0;
        int sum = 0;
        while (x != 0) {
            num = x % 10;
            sum += num;
            x /= 10;
        }
        System.out.println("Ciparu summa ir " + sum);
    }


    static int firstNumberComparing (int x)
    {
        int num = 0;
        int sum = 0;
        while (x != 0) {
            num = x % 10;
            sum += num;
            x /= 10;
        }
        return sum;
    }

    static int secondNumberComparing (int x)
    {
        int num = 0;
        int sum = 0;
        while (x != 0) {
            num = x % 10;
            sum += num;
            x /= 10;
        }
        return sum;
    }

    static void comparing (int x, int y)
    {
        if (x>y) {
            System.out.println("Pirmā skaitļa ciparu summa ir lielāka");
        }
        else if (y > x) {
            System.out.println("Otrā skaitļa ciparu summa ir lielāka");
        }
        else {
            System.out.println("ciparu summa ir vienāda");
        }
    }


    public static void main(String[] args) {
        symbolNumber(userInput());
        comparing(userInput(),userInput());

    }
}