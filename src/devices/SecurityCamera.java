package devices;

import types.Device;
import types.Operation;

public class SecurityCamera implements Device {

    @Override
    public void operate(Operation operation) {
        switch(operation){
            case ON -> record();
            case OFF-> stop();
        }

    }

    private void record(){
        System.out.println("Security camera start recording");
    }

    private void stop(){
        System.out.println("Security camera stop recording");
    }

    @Override
    public String toString() {
        return "SecurityCamera";
    }
}
