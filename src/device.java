import java.util.ArrayList;
import java.util.Scanner;

public class Device{

    static int nextDeviceId = 0;
    int deviceId;
    String deviceName = "";

    public Device(){
        this.deviceId = nextDeviceId;
        nextDeviceId++;
    }

    public int getDeviceId(){
        return deviceId;
    }

    public String getDeviceName(){
        return deviceName;
    }

    public void setDeviceName(String name){
        deviceName = name;
    }


} 

