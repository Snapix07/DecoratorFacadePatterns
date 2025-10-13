package decorators;

import types.IDevice;
import types.Operation;

public class RemoteAccess extends Device {
    public RemoteAccess(IDevice device) {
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
