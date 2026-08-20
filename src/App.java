import java.util.Scanner;


public class App {
    static boolean exit = false;
    public static void main(String[] args) throws Exception {
        int selection = 0;

        while (!exit){
            while (selection != 4){
                selection = MainMenu(); 
                NavigateScreen(selection);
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

    public static void NavigateScreen(int selection){

        switch(selection){
            case 1:
                DisplayUI.displayAddDevice();
                break;
            
            case 2:
                DisplayUI.displayViewDevice();
                break;
            
            case 3:
                DisplayUI.displayDeleteDevice();
                break;
        }
    }






}
