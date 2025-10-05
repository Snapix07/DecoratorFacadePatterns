package decorators;

import types.Device;
import types.Operation;

public class VoiceControlDecorator extends DeviceDecorator{
    public VoiceControlDecorator(Device device) {
        super(device);
    }

    @Override
    public void operate(Operation operation) {
        super.operate(operation);
        switch (operation) {
            case ON -> enableVoiceControl();
            case OFF -> disableVoiceControl();
        }

    }

    private void enableVoiceControl() {
        System.out.println("VoiceControl enable for " + device.toString());
    }
    private void disableVoiceControl() {
        System.out.println("VoiceControl disable for " + device.toString());
    }
}
