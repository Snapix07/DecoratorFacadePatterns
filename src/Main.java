import decorators.EnergySavingDecorator;
import decorators.RemoteAccessDecorator;
import decorators.VoiceControlDecorator;
import devices.Light;
import devices.MusicSystem;
import devices.SecurityCamera;
import devices.Thermostat;
import facade.HomeAutomationFacade;
import types.Operation;


public class Main {
    public static void main(String[] args) {
        // With Facade
//        HomeAutomationFacade home = new HomeAutomationFacade();
//        home.activateNightMode();
//        home.startPartyMode();
//        home.leaveHome();

        // devices
        Light light = new Light();
        MusicSystem musicSystem = new MusicSystem();
        Thermostat thermostat = new Thermostat();
        SecurityCamera securityCamera = new SecurityCamera();

        // decorators
        EnergySavingDecorator energySavingMusic = new EnergySavingDecorator(musicSystem);
        RemoteAccessDecorator remoteAccessThermostat = new RemoteAccessDecorator(thermostat);
        VoiceControlDecorator voiceControlLight = new VoiceControlDecorator(light);

        //1 wrap
        energySavingMusic.operate(Operation.ON);
        remoteAccessThermostat.operate(Operation.ON);
        voiceControlLight.operate(Operation.ON);

        // multiple wrap
        EnergySavingDecorator multipleDecorator = new EnergySavingDecorator(new RemoteAccessDecorator(new VoiceControlDecorator(securityCamera)));
        multipleDecorator.operate(Operation.ON);



    }
}