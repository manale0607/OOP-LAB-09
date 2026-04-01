package Lab09_Tasks;

interface FraudChecker {
    void checkFraud();
}

interface Auditor {
    void generateReport();
}

class Main3 {
    public static void main(String[] args) {

        FraudChecker checker = new FraudChecker() {
            @Override
            public void checkFraud() {
                System.out.println("Fraud check: No suspicious activity detected.");
            }
        };

        Auditor auditor = new Auditor() {
            @Override
            public void generateReport() {
                System.out.println("Auditor report: All transactions are verified and balanced.");
            }
        };

        checker.checkFraud();
        auditor.generateReport();
    }
}