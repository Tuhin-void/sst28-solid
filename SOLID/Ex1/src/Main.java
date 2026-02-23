public class Main {

    public static void main(String[] args) {

        String raw = "name=Riya;email=riya@sst.edu;phone=9876543210;program=CSE";

        FakeDb db = new FakeDb();
        StudentRepository repository = new FakeDbRepository(db);

        StudentParser parser = new StudentParser();
        StudentValidator validator = new StudentValidator();
        OnboardingPrinter printer = new OnboardingPrinter();

        OnboardingService service =
                new OnboardingService(parser, validator, repository, printer);

        service.registerFromRawInput(raw);
    }
}