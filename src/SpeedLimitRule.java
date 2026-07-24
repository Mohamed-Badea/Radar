import java.util.Optional;

public class SpeedLimitRule implements IRule {
    private CarType carType;
    private int maxSpeed;
    private double fee;

    public SpeedLimitRule(CarType carType, int maxSpeed, double fee) {
        this.carType = carType;
        this.maxSpeed = maxSpeed;
        this.fee = fee;
    }

    @Override
    public Optional<Violation> check(Observation obs) {
        if (obs.getCarType() == carType && obs.getSpeed() > maxSpeed) {
            String desc = "speed of " + obs.getSpeed() + " exceeded max allowed " + maxSpeed;
            return Optional.of(new Violation(desc, fee));
        }
        return Optional.empty();
    }

    @Override
    public String getRuleName() {
        return "Speed Limit (" + carType + " > " + maxSpeed + ")";
    }
}