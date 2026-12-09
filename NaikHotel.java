import java.util.Scanner;;
public class NaikHotel {
    public static void main(String[] args) {
        System.out.println("Welcome to Naik Hotel");

        boolean order = true;
        int total = 0;
        do {
            System.out.println("What would you like to order ?");
            Scanner sc = new Scanner(System.in);

            System.out.println("1. Starter");
            System.out.println("2. Main course");
            System.out.println("3. Deseart");
            System.out.println("4. Drinks");
            System.out.println("5. Exit");
            int foodCatagory = sc.nextInt();

            if(foodCatagory == 1){
                System.out.println("1. Manchurian Dry ₹300");
                System.out.println("2. Paneer 65 ₹200");
                System.out.println("3. Panner Chrispy ₹350");
                int foodItem = sc.nextInt();
                System.out.println("Enter Qnt");
                int qnt = sc.nextInt();
                if (foodItem == 1) {
                    total += 300*qnt;
                }
                if (foodItem == 2) {
                    total += 200*qnt;
                }
                if (foodItem == 3) {
                    total += 350*qnt;
                }
            }else if(foodCatagory == 2){
                System.out.println("1. Roti ₹65");
                System.out.println("2. Paneer tikka ₹220");
                System.out.println("3. Chole Bhature ₹350");
                int foodItem = sc.nextInt();
                System.out.println("Enter Qnt");
                int qnt = sc.nextInt();
                if (foodItem == 1) {
                    total += 65*qnt;
                }
                if (foodItem == 2) {
                    total += 220*qnt;
                }
                if (foodItem == 3) {
                    total += 350*qnt;
                }
            }else if(foodCatagory == 3){
                System.out.println("1. Ice Cream ₹50");
                System.out.println("2. Brownie ₹120");
                System.out.println("3. Cake ₹350");
                int foodItem = sc.nextInt();
                System.out.println("Enter Qnt");
                int qnt = sc.nextInt();
                if (foodItem == 1) {
                    total += 50*qnt;
                }
                if (foodItem == 2) {
                    total += 120*qnt;
                }
                if (foodItem == 3) {
                    total += 350*qnt;
                }
            }else if(foodCatagory == 4){
                System.out.println("1. Sprite ₹50");
                System.out.println("2. Juice ₹60");
                System.out.println("3. Milk Shake ₹80");
                int foodItem = sc.nextInt();
                System.out.println("Enter Qnt");
                int qnt = sc.nextInt();
                if (foodItem == 1) {
                    total += 50*qnt;
                }
                if (foodItem == 2) {
                    total += 60*qnt;
                }
                if (foodItem == 3) {
                    total += 80*qnt;
                }
            }else{
                order = false;
            }
        } while (order == true);
        
        int gst = total*9/100;
        System.out.println(total+gst);

        System.out.println("Thank you; Visit again");
    }
}
