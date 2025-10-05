package decorators;

import types.Device;
import types.Operation;

public class EnergySavingDecorator extends DeviceDecorator{
    public EnergySavingDecorator(Device device) {
        super(device);
    }

    @Override
    public void operate(Operation operation) {
        super.operate(operation);
        switch(operation){
            case ON -> enableEnergySaving();
            case OFF -> disableEnergySaving();
        }

    }

    private void enableEnergySaving(){
        System.out.println("Energy saving is enabled for " + device.toString());

    }
    private void disableEnergySaving(){
        System.out.println("Energy saving is disabled for " + device.toString() );
    }
}
