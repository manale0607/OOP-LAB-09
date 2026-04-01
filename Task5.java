package Lab09_Tasks;

interface IVehicle {
    void startEngine();
}

interface IElectricSystem {
    String getEnergyMode();
    void displayStatus();
}

interface IGPSSystem {
    String getNavigationUpdate();
    void displayStatus();
}

class SmartVehicle implements IVehicle, IElectricSystem, IGPSSystem {

    class Engine {
        private boolean running;
        private int internalTemp;

        Engine() {
            this.running = false;
            this.internalTemp = 20;
        }

        void initialize() {
            this.running = true;
            this.internalTemp = 90;
        }

        void shutdown() {
            this.running = false;
            this.internalTemp = 20;
        }

        String getStatus() {
            return "Running: " + running + " | Temperature: " + internalTemp + "°C";
        }

        boolean isRunning() {
            return running;
        }

        int getInternalTemp() {
            return internalTemp;
        }
    }

    private String vehicleId;
    private String model;
    private String startType;
    private int batteryLevel;
    private String energyMode;
    private double gpsLat;
    private double gpsLng;
    private String destination;
    private Engine engine;

    SmartVehicle(String vehicleId, String model, String startType) {
        this.vehicleId = vehicleId;
        this.model = model;
        this.startType = startType;
        this.batteryLevel = 100;
        this.energyMode = "ECO";
        this.gpsLat = 0.0;
        this.gpsLng = 0.0;
        this.destination = null;
        this.engine = new Engine();
    }

    @Override
    public void startEngine() {
        switch (startType.toLowerCase()) {
            case "push":
                System.out.println("Vehicle " + vehicleId + ": Push-button start initiated.");
                break;
            case "remote":
                System.out.println("Vehicle " + vehicleId + ": Remote start activated.");
                break;
            default:
                System.out.println("Vehicle " + vehicleId + ": Standard start engaged.");
        }
        engine.initialize();
        System.out.println("Engine Status: " + engine.getStatus());
    }

    void stopEngine() {
        engine.shutdown();
        System.out.println("Vehicle " + vehicleId + ": Engine stopped. Status: " + engine.getStatus());
    }

    @Override
    public String getEnergyMode() {
        return "Energy Mode: " + energyMode + " | Battery: " + batteryLevel + "%";
    }

    void setEnergyMode(String mode) {
        String[] validModes = {"ECO", "SPORT", "NORMAL"};
        boolean valid = false;
        for (String m : validModes) {
            if (m.equalsIgnoreCase(mode)) {
                valid = true;
                break;
            }
        }
        if (valid) {
            this.energyMode = mode.toUpperCase();
            System.out.println("Energy mode switched to " + this.energyMode);
        } else {
            System.out.println("Invalid mode. Choose from ECO, SPORT, NORMAL.");
        }
    }

    @Override
    public String getNavigationUpdate() {
        if (destination != null) {
            return "Navigating to " + destination + " from coordinates (" + gpsLat + ", " + gpsLng + ")";
        }
        return "GPS Active. Current Position: (" + gpsLat + ", " + gpsLng + "). No destination set.";
    }

    void setDestination(String destination, double lat, double lng) {
        this.destination = destination;
        this.gpsLat = lat;
        this.gpsLng = lng;
        System.out.println("Destination set to " + destination);
    }

    @Override
    public void displayStatus() {
        System.out.println("---------------------------------------------");
        System.out.println("  SMART VEHICLE STATUS — " + model);
        System.out.println("---------------------------------------------");
        System.out.println("  Vehicle ID   : " + vehicleId);
        System.out.println("  Start Type   : " + capitalize(startType));
        System.out.println("  " + getEnergyMode());
        System.out.println("  GPS Update   : " + getNavigationUpdate());
        System.out.println("  Engine       : " + (engine.isRunning() ? "Running" : "Off") + " | Temp: " + engine.getInternalTemp() + "°C");
        System.out.println("---------------------------------------------");
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    String getVehicleId() { return vehicleId; }
    String getModel() { return model; }
}

class PushStartVehicle extends SmartVehicle {
    PushStartVehicle(String vehicleId, String model) {
        super(vehicleId, model, "push");
    }
}

class RemoteStartVehicle extends SmartVehicle {
    RemoteStartVehicle(String vehicleId, String model) {
        super(vehicleId, model, "remote");
    }
}

class Main5 {
    public static void main(String[] args) {
        PushStartVehicle car1 = new PushStartVehicle("V001", "Tesla Model X");
        car1.startEngine();
        car1.setEnergyMode("SPORT");
        car1.setDestination("Karachi Airport", 24.9008, 67.1681);
        car1.displayStatus();
        car1.stopEngine();

        System.out.println();

        RemoteStartVehicle car2 = new RemoteStartVehicle("V002", "BMW iX");
        car2.startEngine();
        car2.setEnergyMode("ECO");
        car2.setDestination("Lahore", 31.5204, 74.3587);
        car2.displayStatus();
    }
}
