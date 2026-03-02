public class EvaluationPipeline {

    private final PlagiarismService plagiarism;
    private final GradingService grader;
    private final ReportingService writer;
    private final RubricProvider rubricProvider;

    public EvaluationPipeline(
            PlagiarismService plagiarism,
            GradingService grader,
            ReportingService writer,
            RubricProvider rubricProvider) {

        this.plagiarism = plagiarism;
        this.grader = grader;
        this.writer = writer;
        this.rubricProvider = rubricProvider;
    }

    public void evaluate(Submission sub) {

        Rubric rubric = rubricProvider.get();

        int plag = plagiarism.check(sub);
        System.out.println("PlagiarismScore=" + plag);

        int code = grader.grade(sub, rubric);
        System.out.println("CodeScore=" + code);

        String reportName = writer.write(sub, plag, code);
        System.out.println("Report written: " + reportName);

        int total = plag + code;
        String result = (total >= 90) ? "PASS" : "FAIL";
        System.out.println("FINAL: " + result + " (total=" + total + ")");
    }
}