import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Use Scanner and sysout.
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name");
        String name = sc.nextLine();
        System.out.println("Hello " + name);

        // print 123 to 78 with out using "123" and "78" in for args.
        // Soln1
        for(int i = 124; i > 77; i--){
            if(i!=124){
                System.out.println(i);
            }
        }

        // Write a prog to accept min value and max value from user and display output.
        // Scanner sc = new Scanner(System.in);
        System.out.println("Enter minimum");
        int minimum = sc.nextInt();
        System.out.println("Enter maximum");
        int maximum = sc.nextInt();

        if(maximum>minimum){
            for(int i = minimum; i <= maximum; i++){
                System.out.println(i);
            }
        }
        else{
            for(int i = minimum; i >= maximum; i--){
                System.out.println(i);
            }
        }
    }
}




// name

// do :- menue
// s,m,d,drin
// menue name,price (switch)
// order next y/n

// bill
// thank you


