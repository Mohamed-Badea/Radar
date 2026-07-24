import java.util.Optional;

public interface IRule {
    Optional<Violation> check(Observation obs);
    String getRuleName();
}