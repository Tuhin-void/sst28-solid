import java.util.*;

class EligibilityResult {

    private boolean eligible = true;
    private final List<String> reasons = new ArrayList<>();

    public void fail(String reason) {
        eligible = false;
        reasons.add(reason);
    }

    public boolean isEligible() {
        return eligible;
    }

    public List<String> getReasons() {
        return reasons;
    }
}