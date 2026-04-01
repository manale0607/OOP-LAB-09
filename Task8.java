package Lab09_Tasks;

interface IAppliance {
    void turnOn();
}

interface IVoiceControl {
    void executeCommand(String command);
}

interface IRemoteControl {
    void executeCommand(String command);
}

class SmartAppliance implements IAppliance, IVoiceControl, IRemoteControl {

    class Settings {
        private int brightness;
        private int volume;
        private String mode;

        Settings() {
            this.brightness = 50;
            this.volume = 30;
            this.mode = "AUTO";
        }

        void setBrightness(int brightness) {
            this.brightness = brightness;
            System.out.println("  Brightness set to " + brightness + "%");
        }

        void setVolume(int volume) {
            this.volume = volume;
            System.out.println("  Volume set to " + volume + "%");
        }

        void setMode(String mode) {
            this.mode = mode;
            System.out.println("  Mode set to " + mode);
        }

        void printSettings() {
            System.out.println("  Brightness : " + brightness + "%");
            System.out.println("  Volume     : " + volume + "%");
            System.out.println("  Mode       : " + mode);
        }
    }

    private String deviceId;
    private String applianceName;
    private String applianceType;
    private boolean isOn;
    private Settings settings;

    SmartAppliance(String deviceId, String applianceName, String applianceType) {
        this.deviceId = deviceId;
        this.applianceName = applianceName;
        this.applianceType = applianceType;
        this.isOn = false;
        this.settings = new Settings();
    }

    @Override
    public void turnOn() {
        isOn = true;
        switch (applianceType.toLowerCase()) {
            case "tv":
                System.out.println(applianceName + ": Display powering on, loading home screen...");
                break;
            case "ac":
                System.out.println(applianceName + ": Compressor starting, cooling initiated...");
                break;
            case "light":
                System.out.println(applianceName + ": Light switching on at current brightness...");
                break;
            default:
                System.out.println(applianceName + ": Powering on...");
        }
    }

    void turnOff() {
        isOn = false;
        System.out.println(applianceName + ": Powering off.");
    }

    @Override
    public void executeCommand(String command) {
        System.out.println("[VOICE] " + applianceName + " received voice command: \"" + command + "\"");
        processCommand(command);
    }

    void executeRemoteCommand(String command) {
        System.out.println("[REMOTE] " + applianceName + " received remote command: \"" + command + "\"");
        processCommand(command);
    }

    private void processCommand(String command) {
        switch (command.toLowerCase()) {
            case "turn on":
                turnOn();
                break;
            case "turn off":
                turnOff();
                break;
            case "increase brightness":
                settings.setBrightness(Math.min(100, 75));
                break;
            case "set night mode":
                settings.setMode("NIGHT");
                break;
            case "set volume 50":
                settings.setVolume(50);
                break;
            default:
                System.out.println("  Command not recognized: " + command);
        }
    }

    void configureSettings(int brightness, int volume, String mode) {
        settings.setBrightness(brightness);
        settings.setVolume(volume);
        settings.setMode(mode);
    }

    void displayStatus() {
        System.out.println("---------------------------------------------");
        System.out.println("  SMART HOME — APPLIANCE STATUS");
        System.out.println("---------------------------------------------");
        System.out.println("  Device ID    : " + deviceId);
        System.out.println("  Appliance    : " + applianceName);
        System.out.println("  Type         : " + capitalize(applianceType));
        System.out.println("  Power        : " + (isOn ? "ON" : "OFF"));
        System.out.println("  Settings:");
        settings.printSettings();
        System.out.println("---------------------------------------------");
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    String getDeviceId() { return deviceId; }
    String getApplianceName() { return applianceName; }
}

class SmartTV extends SmartAppliance {
    SmartTV(String deviceId, String name) {
        super(deviceId, name, "tv");
    }
}

class SmartAC extends SmartAppliance {
    SmartAC(String deviceId, String name) {
        super(deviceId, name, "ac");
    }
}

class SmartLight extends SmartAppliance {
    SmartLight(String deviceId, String name) {
        super(deviceId, name, "light");
    }
}

class Main8 {
    public static void main(String[] args) {
        SmartTV tv = new SmartTV("D001", "Living Room TV");
        tv.turnOn();
        tv.executeCommand("set volume 50");
        tv.executeRemoteCommand("increase brightness");
        tv.displayStatus();

        System.out.println();

        SmartAC ac = new SmartAC("D002", "Bedroom AC");
        ac.turnOn();
        ac.executeCommand("set night mode");
        ac.configureSettings(40, 20, "COOL");
        ac.displayStatus();

        System.out.println();

        SmartLight light = new SmartLight("D003", "Kitchen Light");
        light.executeCommand("turn on");
        light.executeRemoteCommand("increase brightness");
        light.displayStatus();
    }
}
