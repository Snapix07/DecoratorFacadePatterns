package decorators;

import types.DeviceDecorator;
import types.IDevice;
import java.util.List;

public class VoiceControl extends DeviceDecorator {

    public VoiceControl(IDevice decoratedDevice) {
        super(decoratedDevice);
    }


    private void enableVoiceControl() {
        System.out.println("VoiceControl enabled for " + decoratedDevice.getName());
    }

    @Override
    public List<String> getDecorators() {
        List<String> decorators = decoratedDevice.getDecorators();
        decorators.add("VoiceControl");
        return decorators;
    }

    @Override
    public String getBaseType() {
        return decoratedDevice.getBaseType();
    }

    @Override
    public String toString() {
        return super.toString() + " [VoiceControl]";
    }
}