package builder;

import decorators.*;
import types.IDevice;

public class DeviceBuilder {
    private IDevice device;

    public DeviceBuilder(IDevice baseDevice) {
        this.device = baseDevice;
    }

    public DeviceBuilder withVoiceControl() {
        this.device = new VoiceControl(this.device);
        return this;
    }

    public DeviceBuilder withEnergySaving() {
        this.device = new EnergySaving(this.device);
        return this;
    }

    public DeviceBuilder withRemoteAccess() {
        this.device = new RemoteAccess(this.device);
        return this;
    }

    public IDevice build() {
        return this.device;
    }
}