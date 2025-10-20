package decorators;

import types.DeviceDecorator;
import types.IDevice;
import java.util.List;

public class EnergySaving extends DeviceDecorator {

    public EnergySaving(IDevice decoratedDevice) {
        super(decoratedDevice);
    }


    private void enableEnergySaving() {
        System.out.println("EnergySaving enabled for " + decoratedDevice.getName());
    }

    @Override
    public List<String> getDecorators() {
        List<String> decorators = decoratedDevice.getDecorators();
        decorators.add("EnergySaving");
        return decorators;
    }

    @Override
    public String getBaseType() {
        return decoratedDevice.getBaseType();
    }

    @Override
    public String toString() {
        return super.toString() + " [EnergySaving]";
    }
}