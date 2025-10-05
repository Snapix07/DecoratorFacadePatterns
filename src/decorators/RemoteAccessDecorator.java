package decorators;

import types.Device;
import types.Operation;

public class RemoteAccessDecorator extends DeviceDecorator{
    public RemoteAccessDecorator(Device device) {
        super(device);
    }

    @Override
    public void operate(Operation operation) {
        super.operate(operation);
        switch (operation) {
            case ON -> remoteAccess();
        }
    }

    private void remoteAccess() {
        System.out.println("remote access enabled for " + device.toString());
    }
}
