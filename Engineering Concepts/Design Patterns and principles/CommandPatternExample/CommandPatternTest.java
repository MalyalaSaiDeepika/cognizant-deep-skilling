public class CommandPatternTest {

    public static void main(String[] args) {

        Light light = new Light();

        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);

        RemoteControl remote = new RemoteControl();

        // Turn ON light
        remote.setCommand(lightOn);
        remote.pressButton();

        // Turn OFF light
        remote.setCommand(lightOff);
        remote.pressButton();
    }
}