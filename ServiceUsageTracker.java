import java.util.Scanner;
public class ServiceUsageTracker{
static double TotalAvailableUnits=100;
static  double UsedUnits=0;
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    int choices;
    do {
        System.out.println("---Service Usage Tracker Menu---");
        System.out.println("1.consume Service units");
        System.out.println("2.Check Remaining Units");
        System.out.println("3.View Usage Percentage");
        System.out.println("4.Reset Usage");
        System.out.println("0.Exit");
        System.out.println("Enter your choice:");

        choices = sc.nextInt();

        switch (choices) {
            case 1:
                System.out.println("Enter the units to consume");
                double unitsToConsume = sc.nextDouble();
                consumeUnits(unitsToConsume);
                break;
            case 2:
                checkRemainingUnits();
                break;
            case 3:
                calculateUsagePercentage();
                break;
            case 4:
                UsedUnits = 0;
                System.out.println("Usage has been reset.");
                break;
            case 0:
                System.out.println("Exiting system...");
                break;
            default:
                System.out.println("Invalid choice, please try again .");
        }
    } while (choices !=0);
    sc.close();
}
        public static void consumeUnits(double units){
            double remainingUnits = TotalAvailableUnits - UsedUnits;
            if (units <= 0) {
                System.out.println("Error: Negative or zero inputs not allowed ");
            } else if (units > remainingUnits) {

                System.out.println("the units are not enough");
            } else {
                UsedUnits += units;
                System.out.println(units + "units succesfully consumed . Remaining units:");
            }
        }
        public static void  checkRemainingUnits() {
                double remainingUnits = TotalAvailableUnits - UsedUnits;
                System.out.println("Remaining Units:" + remainingUnits);
            }
        public static void calculateUsagePercentage() {
            if (TotalAvailableUnits == 0) {
                System.out.println("Error:can not be divised by zero ");
            } else {
                double usagePercentage = (UsedUnits / TotalAvailableUnits * 100);
                System.out.printf("Used percentage: %.2f%%\n", usagePercentage);

            }
        }}


