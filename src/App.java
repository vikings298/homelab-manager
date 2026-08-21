import java.util.Scanner;


public class App {
    static boolean exit = false;
    static DeviceManager deviceManager = new DeviceManager();
    static String choice = "";
    public static void main(String[] args) throws Exception {
        int selection = 0;

        while (!exit){
            while (selection != 4){
                selection = MainMenu(); 
                NavigateScreen(selection);
                deviceManager.viewDevice();
            }
        }
    }



    public static int MainMenu(){
        Scanner scanner = new Scanner(System.in);
        String menuSelection = "";
        int selection = 0;
        
        DisplayUI.displayMainMenu();
        menuSelection = scanner.nextLine().trim();
        try{
            selection = Integer.parseInt(menuSelection);

            if (selection <1 || selection > 4){
                System.out.println("Please enter a number between 1 and 4");
            }
        }
        catch (NumberFormatException e){
            System.out.println("Please enter a valid number");
        }
    
        exit = true;
        return selection;
    }




    //Handles screen navigation based on user input
    public static void NavigateScreen(int selection){

        switch(selection){
            case 1:
                AddDevices();
                break;
            
            case 2:
                DisplayUI.displayViewDevice();
                break;
            
            case 3:
                DisplayUI.displayDeleteDevice();
                break;
        }

    }


    public static void AddDevices(){
        choice = DisplayUI.AddDeviceScreen();
        if (choice.equalsIgnoreCase("y")){
            Device device = new Device();
            deviceManager.addDevice(device);
        }

    }

    public static void DisplayDevice(){
        

    }






}
