package Lab09_Tasks;

interface IPatient {
    void getTreatment();
}

interface IInsuranceService {
    String getCoverageDetails();
    void displayServiceStatus();
}

interface IEmergencyService {
    String getEmergencyResponse();
    void displayServiceStatus();
}

class Patient implements IPatient, IInsuranceService, IEmergencyService {

    class MedicalHistory {
        private String[] records;
        private int count;
        private String bloodType;

        MedicalHistory(String bloodType) {
            this.records = new String[100];
            this.count = 0;
            this.bloodType = bloodType;
        }

        void addRecord(String record) {
            records[count++] = record;
            System.out.println("Medical record added: " + record);
        }

        String getBloodType() {
            return bloodType;
        }

        void printHistory() {
            System.out.println("  Blood Type : " + bloodType);
            System.out.println("  Records    :");
            if (count == 0) {
                System.out.println("    No records found.");
            } else {
                for (int i = 0; i < count; i++) {
                    System.out.println("    - " + records[i]);
                }
            }
        }
    }

    private String patientId;
    private String name;
    private String patientType;
    private String insuranceProvider;
    private String coverageLevel;
    private boolean emergencyActive;
    private MedicalHistory medicalHistory;

    Patient(String patientId, String name, String patientType, String bloodType, String insuranceProvider, String coverageLevel) {
        this.patientId = patientId;
        this.name = name;
        this.patientType = patientType;
        this.insuranceProvider = insuranceProvider;
        this.coverageLevel = coverageLevel;
        this.emergencyActive = false;
        this.medicalHistory = new MedicalHistory(bloodType);
    }

    @Override
    public void getTreatment() {
        switch (patientType.toLowerCase()) {
            case "general":
                System.out.println("Patient " + name + ": Receiving standard outpatient treatment.");
                break;
            case "surgical":
                System.out.println("Patient " + name + ": Scheduled for surgical procedure in Operation Theater.");
                break;
            case "icu":
                System.out.println("Patient " + name + ": Under intensive care monitoring in ICU.");
                break;
            default:
                System.out.println("Patient " + name + ": Receiving general treatment.");
        }
    }

    @Override
    public String getCoverageDetails() {
        return "Insurance Provider: " + insuranceProvider + " | Coverage Level: " + coverageLevel;
    }

    @Override
    public String getEmergencyResponse() {
        if (emergencyActive) {
            return "EMERGENCY ACTIVE for " + name + " | Response team dispatched immediately.";
        }
        return "No active emergency for patient " + name + ".";
    }

    void triggerEmergency() {
        this.emergencyActive = true;
        System.out.println("Emergency triggered for patient " + name + "!");
    }

    void resolveEmergency() {
        this.emergencyActive = false;
        System.out.println("Emergency resolved for patient " + name + ".");
    }

    void addMedicalRecord(String record) {
        medicalHistory.addRecord(record);
    }

    @Override
    public void displayServiceStatus() {
        System.out.println("---------------------------------------------");
        System.out.println("  SMART HEALTHCARE — PATIENT SERVICE STATUS");
        System.out.println("---------------------------------------------");
        System.out.println("  Patient ID   : " + patientId);
        System.out.println("  Name         : " + name);
        System.out.println("  Type         : " + capitalize(patientType));
        System.out.println("  " + getCoverageDetails());
        System.out.println("  Emergency    : " + getEmergencyResponse());
        System.out.println("  Medical History:");
        medicalHistory.printHistory();
        System.out.println("---------------------------------------------");
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1).toLowerCase();
    }

    String getPatientId() { return patientId; }
    String getName() { return name; }
}

class GeneralPatient extends Patient {
    GeneralPatient(String patientId, String name, String bloodType, String insuranceProvider, String coverageLevel) {
        super(patientId, name, "general", bloodType, insuranceProvider, coverageLevel);
    }
}

class SurgicalPatient extends Patient {
    SurgicalPatient(String patientId, String name, String bloodType, String insuranceProvider, String coverageLevel) {
        super(patientId, name, "surgical", bloodType, insuranceProvider, coverageLevel);
    }
}

class ICUPatient extends Patient {
    ICUPatient(String patientId, String name, String bloodType, String insuranceProvider, String coverageLevel) {
        super(patientId, name, "icu", bloodType, insuranceProvider, coverageLevel);
    }
}

class Main7 {
    public static void main(String[] args) {
        GeneralPatient p1 = new GeneralPatient("P1", "Ahmed", "B+", "MediCare", "Standard");
        p1.addMedicalRecord("Diagnosed with seasonal flu");
        p1.addMedicalRecord("Prescribed antivirals");
        p1.getTreatment();
        p1.displayServiceStatus();

        System.out.println();

        SurgicalPatient p2 = new SurgicalPatient("P2", "Sara", "O+", "HealthShield", "Premium");
        p2.addMedicalRecord("Appendicitis confirmed via ultrasound");
        p2.getTreatment();
        p2.displayServiceStatus();

        System.out.println();

        ICUPatient p3 = new ICUPatient("P3", "Bilal", "A-", "CareFirst", "Critical");
        p3.addMedicalRecord("Cardiac arrest history");
        p3.addMedicalRecord("Currently on ventilator support");
        p3.triggerEmergency();
        p3.getTreatment();
        p3.displayServiceStatus();
        p3.resolveEmergency();
    }
}