package facade;

import decorators.EnergySaving;
import devices.Light;
import devices.MusicSystem;
import devices.SecurityCamera;
import devices.Thermostat;
import types.Operation;

import java.util.Timer;
import java.util.TimerTask;

public class HomeAutomation {
    private Light light = new Light();
    private MusicSystem musicSystem = new MusicSystem();
    private Thermostat thermostat = new Thermostat();
    private EnergySaving energySave = new EnergySaving(new Thermostat());
    private SecurityCamera securityCamera = new SecurityCamera();

    //async to be like a real request
    Timer timer = new Timer();


    public void activateNightMode(){
        System.out.println("Night Mode Activating...");
        timer.schedule(new TimerTask() {

            @Override
            public void run() {
                light.operate(Operation.OFF);
                energySave.operate(Operation.ON);
                securityCamera.operate(Operation.ON);
            }
        },2000);

    }

    public void startPartyMode(){
        System.out.println("Party Mode Activating...");
        timer.schedule(new TimerTask() {

            @Override
            public void run() {
                light.operate(Operation.PARTY_MODE);
                musicSystem.operate(Operation.PARTY_MODE);
            }
        },1250);

    }
    public void leaveHome(){
        System.out.println("Leaving Home.Turning off all devices...");
        light.operate(Operation.OFF);
        musicSystem.operate(Operation.OFF);
        thermostat.operate(Operation.OFF);
        securityCamera.operate(Operation.ON);
    }
}
