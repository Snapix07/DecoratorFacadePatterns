package devices;

import types.IDevice;
import types.Operation;

public class SecurityCamera implements IDevice {
    private boolean isOn = false;
    @Override
    public void operate(Operation operation) {
        switch(operation){
            case ON -> record();
            case OFF-> stop();
        }

    }

    @Override
    public Boolean isOn() {
        return isOn;
    }

    private void record(){
        System.out.println(isOn ?  "Security camera already started recording": "Security camera start recording");
        isOn = true;
    }

    private void stop(){
        System.out.println(!isOn?"Security camera already stopped recording" : "Security camera stop recording");
        isOn = false;
    }

    @Override
    public String toString() {
        return "SecurityCamera";
    }
}
