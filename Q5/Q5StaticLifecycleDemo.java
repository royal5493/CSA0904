public class Q5StaticLifecycleDemo {
    static class HealthCentreRegistry {
        private static int tokenSequence = 0;
        private static int totalRegisteredPatients = 0;
        private final String patientId;
        private final String name;
        private final int token;

        public HealthCentreRegistry(String patientId, String name) {
            this.patientId = patientId;
            this.name = name;
            this.token = nextToken();
            totalRegisteredPatients++;
        }

        public static int nextToken() {
            return ++tokenSequence;
        }

        public static int getTotalRegisteredPatients() {
            return totalRegisteredPatients;
        }

        public static void resetDailyTokens() {
            tokenSequence = 0;
        }

        @Override
        public String toString() {
            return String.format("Token #%d -> %s (%s)", token, name, patientId);
        }
    }

    public static void main(String[] args) {
        HealthCentreRegistry r1 = new HealthCentreRegistry("PAT-01", "Lakshmi");
        HealthCentreRegistry r2 = new HealthCentreRegistry("PAT-02", "Suresh");
        System.out.println(r1);
        System.out.println(r2);
        System.out.println("Total Registered Patients (static): " + HealthCentreRegistry.getTotalRegisteredPatients());

        // Object life-cycle & GC eligibility
        r1 = null; // First object now has no live strong references -> eligible for GC
        System.out.println("r1 set to null -> original PAT-01 object is now eligible for Garbage Collection.");
        HealthCentreRegistry.resetDailyTokens();
        HealthCentreRegistry r3 = new HealthCentreRegistry("PAT-03", "Meera");
        System.out.println("After daily reset: " + r3);
    }
}
