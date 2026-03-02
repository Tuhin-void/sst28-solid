public class CodeGrader implements GradingService {

    @Override
    public int grade(Submission s, Rubric r) {
        int base = Math.min(50, 50 + s.code.length() % 40);
        return base + r.bonus;
    }
}