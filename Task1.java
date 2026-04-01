package Lab09_Tasks;

interface WiFi {
    default void connect() {
        System.out.println("Connected via WiFi");
    }
}

interface Bluetooth {
    default void connect() {
        System.out.println("Connected via Bluetooth");
    }
}

class SmartDevice implements WiFi, Bluetooth {

    private String deviceName;

    public SmartDevice(String deviceName) {
        this.deviceName = deviceName;
    }

    @Override
    public void connect() {
        System.out.println(deviceName + " is connecting...");
        WiFi.super.connect();
        Bluetooth.super.connect();
    }

    public String getDeviceName() { return deviceName; }
}

class FAST {

    private String universityName;

    public FAST(String universityName) {
        this.universityName = universityName;
    }

    class Department {

        private String deptName;
        private SmartDevice device;

        public Department(String deptName, SmartDevice device) {
            this.deptName = deptName;
            this.device   = device;
        }

        public void showInfo() {
            System.out.println("University : " + universityName);
            System.out.println("Department : " + deptName);
            System.out.print  ("Device     : " + device.getDeviceName() + " | ");
            device.connect();
        }
    }
}

class Main1 {
    public static void main(String[] args) {

        SmartDevice laptop = new SmartDevice("Laptop1");
        SmartDevice sensor = new SmartDevice("Sensor1");

        FAST uni = new FAST("FAST-NUCES");

        FAST.Department cs = uni.new Department("Computer Science", laptop);
        FAST.Department ee = uni.new Department("Electrical Eng.",  sensor);

        cs.showInfo();
        System.out.println();
        ee.showInfo();
    }
}
