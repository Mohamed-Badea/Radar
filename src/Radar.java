import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Radar {
    private List<IRule> rules = new ArrayList<>();
    private List<Fine> issuedFines = new ArrayList<>();
    private Map<String, Integer> ruleViolationCounts = new HashMap<>();

    public void addRule(IRule rule) {
        rules.add(rule);
        ruleViolationCounts.put(rule.getRuleName(), 0);
    }

    public void processObservation(Observation obs) {
        List<Violation> detectedViolations = new ArrayList<>();

        for (IRule rule : rules) {
            Optional<Violation> violationOpt = rule.check(obs);
            if (violationOpt.isPresent()) {
                detectedViolations.add(violationOpt.get());
                ruleViolationCounts.put(rule.getRuleName(), ruleViolationCounts.get(rule.getRuleName()) + 1);
            }
        }

        if (!detectedViolations.isEmpty()) {
            Fine fine = new Fine(obs.getPlateNumber(), detectedViolations);
            issuedFines.add(fine);
            fine.printFine();
            System.out.println("-------------------------------------");
        }
    }

    public void getAllFines() {
        System.out.println("\n=== ALL ISSUED FINES ===");
        for (Fine f : issuedFines) {
            System.out.println("Plate: " + f.getPlateNumber() + " | Total Amount: " + (int) f.getTotalAmount() + " EGP");
        }
    }

    public void getAllViolatedRulesWithCount() {
        System.out.println("\n=== VIOLATED RULES COUNT ===");
        for (Map.Entry<String, Integer> entry : ruleViolationCounts.entrySet()) {
            System.out.println("Rule: " + entry.getKey() + " | Violations: " + entry.getValue());
        }
    }
}