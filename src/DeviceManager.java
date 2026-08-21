import java.util.ArrayList;
import java.util.Scanner;

public class DeviceManager {
    Scanner scanner = new Scanner(System.in);

    static ArrayList<Device> devices = new ArrayList<>();

    public void addDevice(Device device){
        System.out.println("Enter device name:");
        String name = scanner.nextLine();
        device.setDeviceName(name);
        devices.add(device);
        System.out.println("Successfully added device\n" + "Device Name: " + device.getDeviceName() + "\nId: " + device.getDeviceId());
        
    }

    public void viewDevice(){

        System.out.println(devices.get(0).getDeviceName());
    }
    
}
