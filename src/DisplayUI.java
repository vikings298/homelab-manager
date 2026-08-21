import java.util.Scanner;

public class DisplayUI{

    static Scanner scanner = new Scanner(System.in);

    //Display screen for main menu
    public static void displayMainMenu(){

        System.out.println("1: Add Device");
        System.out.println("2: View Device");
        System.out.println("3: Delete Device");
        System.out.println("4: Exit");
    }


    //Display screen for View Device
    // public static void displayViewDevice(){
    //     System.out.println("Device name: " + deviceName);
    //     System.out.println("Desc: " + deviceDesc);
    // }

    //Display screen for Delete Device
    public static String displayDeleteDevice(){
        System.out.println("Delete a device? (Enter 'y' to continue)");
        String choice = scanner.nextLine().trim();
        System.out.println("Enter the device ID to delete: ");
        return choice;
    }

    //Displays and prompts user to add a device
    public static String AddDeviceScreen(){
        System.out.println("Enter a new device? (Enter 'y' to continue)");
        String choice = scanner.nextLine().trim();
        return choice;
    }



}