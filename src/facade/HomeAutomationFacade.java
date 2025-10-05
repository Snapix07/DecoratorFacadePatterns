package facade;

import decorators.EnergySavingDecorator;
import devices.Light;
import devices.MusicSystem;
import devices.SecurityCamera;
import devices.Thermostat;
import types.Operation;

public class HomeAutomationFacade {
    private Light light = new Light();
    private MusicSystem musicSystem = new MusicSystem();
    private Thermostat thermostat = new Thermostat();
    private EnergySavingDecorator energySave = new EnergySavingDecorator(new Thermostat());
    private SecurityCamera securityCamera = new SecurityCamera();

    public void activateNightMode(){
        light.operate(Operation.OFF);
        energySave.operate(Operation.ON);
        securityCamera.operate(Operation.ON);
    }
    public void startPartyMode(){
        light.operate(Operation.PARTY_MODE);
        musicSystem.operate(Operation.PARTY_MODE);
    }
    public void leaveHome(){
        light.operate(Operation.OFF);
        musicSystem.operate(Operation.OFF);
        thermostat.operate(Operation.OFF);
        securityCamera.operate(Operation.ON);
    }
}
