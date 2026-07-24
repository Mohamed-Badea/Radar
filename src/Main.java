public class Main {
    public static void main(String[] args) {
        Radar radar = new Radar();

        // Register default rules
        radar.addRule(new SpeedLimitRule(CarType.TRUCK, 60, 300));
        radar.addRule(new SpeedLimitRule(CarType.PRIVATE, 80, 300));
        radar.addRule(new SeatbeltRule(100));

        // Test Observations
        Observation obs1 = new Observation("ABC1234", "2026-07-24", CarType.PRIVATE, 94, SeatbeltStatus.NOT_FASTENED);
        Observation obs2 = new Observation("XYZ9876", "2026-07-24", CarType.TRUCK, 75, SeatbeltStatus.FASTENED);
        Observation obs3 = new Observation("CAR0000", "2026-07-24", CarType.PRIVATE, 70, SeatbeltStatus.FASTENED);

        // Process observations
        System.out.println("=== PROCESSING RADAR OBSERVATIONS ===\n");
        radar.processObservation(obs1);
        radar.processObservation(obs2);
        radar.processObservation(obs3);

        // Summaries
        radar.getAllFines();
        radar.getAllViolatedRulesWithCount();
    }
}