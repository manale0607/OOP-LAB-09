package Lab09_Tasks;

interface IoTDevice {
    void connect();

    default void update() {
        System.out.println("Updating IoT device with latest firmware...");
    }

    static void info() {
        System.out.println("IoT Device Interface - Manages smart connected devices.");
    }
}

class SmartSensor implements IoTDevice {
    private String sensorId;

    SmartSensor(String sensorId) {
        this.sensorId = sensorId;
    }

    @Override
    public void connect() {
        System.out.println("SmartSensor " + sensorId + " connected to network.");
    }
}

class SmartCamera implements IoTDevice {
    private String cameraId;

    SmartCamera(String cameraId) {
        this.cameraId = cameraId;
    }

    @Override
    public void connect() {
        System.out.println("SmartCamera " + cameraId + " connected to network.");
    }

    @Override
    public void update() {
        System.out.println("SmartCamera " + cameraId + ": Applying camera-specific firmware patch...");
    }
}

class Main6 {
    public static void main(String[] args) {
        IoTDevice.info();

        System.out.println();

        SmartSensor sensor = new SmartSensor("S1");
        sensor.connect();
        sensor.update();

        System.out.println();

        SmartCamera camera = new SmartCamera("C1");
        camera.connect();
        camera.update();
    }
}
