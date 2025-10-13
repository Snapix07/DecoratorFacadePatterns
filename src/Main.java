import decorators.EnergySaving;
import decorators.RemoteAccess;
import decorators.VoiceControl;
import devices.Light;
import devices.MusicSystem;
import devices.SecurityCamera;
import devices.Thermostat;
import facade.HomeAutomation;
import types.Operation;


public class Main {
    public static void main(String[] args) {
        // With Facade
        HomeAutomation home = new HomeAutomation();
        home.activateNightMode();
        home.startPartyMode();
        home.leaveHome();

//        // devices
//        Light light = new Light();
//        MusicSystem musicSystem = new MusicSystem();
//        Thermostat thermostat = new Thermostat();
//        SecurityCamera securityCamera = new SecurityCamera();
//
//        // decorators
//        EnergySaving energySavingMusic = new EnergySaving(musicSystem);
//        RemoteAccess remoteAccessThermostat = new RemoteAccess(thermostat);
//        VoiceControl voiceControlLight = new VoiceControl(light);
//
//        //1 wrap
//        energySavingMusic.operate(Operation.ON);
//        remoteAccessThermostat.operate(Operation.ON);
//        voiceControlLight.operate(Operation.ON);
//
//        // multiple wrap
//        EnergySaving multipleDecorator = new EnergySaving(new RemoteAccess(new VoiceControl(securityCamera)));
//        multipleDecorator.operate(Operation.ON);



    }
}