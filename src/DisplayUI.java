public class DisplayUI{

    //Display screen for main menu
    public static void displayMainMenu(){

        System.out.println("1: Add Device");
        System.out.println("2: View Device");
        System.out.println("3: Delete Device");
        System.out.println("4: Exit");
    }

    //Display screen for Add Device
    public static void displayAddDevice(){
        System.out.println("Device name: ");
        System.out.println("Desc: ");
    }

    //Display screen for View Device
        public static void displayViewDevice(){
        
            String deviceName = "";
            String deviceDesc = "";
            System.out.println("Device name: " + deviceName);
            System.out.println("Desc: " + deviceDesc);
    }

    //Display screen for Delete Device
    public static void displayDeleteDevice(){
        System.out.println("Enter the device ID to delete: ");
    }



}