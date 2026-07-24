import java.util.Optional;

public class SeatbeltRule implements IRule {
    private double fee;

    public SeatbeltRule(double fee) {
        this.fee = fee;
    }

    @Override
    public Optional<Violation> check(Observation obs) {
        if (obs.getSeatbeltStatus() == SeatbeltStatus.NOT_FASTENED) {
            return Optional.of(new Violation("Seatbelt not fastned", fee));
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "Seatbelt Unfastened";
    }
}