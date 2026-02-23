import java.util.List;

class OnboardingService {

    private StudentParser parser;
    private StudentValidator validator;
    private StudentRepository repository;
    private OnboardingPrinter printer;

    public OnboardingService(StudentParser parser,
                             StudentValidator validator,
                             StudentRepository repository,
                             OnboardingPrinter printer) {

        this.parser = parser;
        this.validator = validator;
        this.repository = repository;
        this.printer = printer;
    }

    public void registerFromRawInput(String raw) {

        printer.printHeader();
        printer.printInput(raw);

        ParsedStudent parsed = parser.parse(raw);

        List<String> errors = validator.validate(parsed);

        if (!errors.isEmpty()) {
            printer.printErrors(errors);
            return;
        }

        String id = IdUtil.generateId();

        StudentRecord record = new StudentRecord(
                id,
                parsed.name,
                parsed.email,
                parsed.phone,
                parsed.program
        );

        repository.save(record);

        printer.printSuccess(record, repository.count());
        printer.printDbDump(repository.findAll());
    }
}