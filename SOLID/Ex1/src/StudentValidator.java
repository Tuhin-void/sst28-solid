import java.util.*;

class StudentValidator {

    private static final Set<String> ALLOWED_PROGRAMS =
            new HashSet<>(Arrays.asList("CSE", "ECE", "ME", "CE"));

    public List<String> validate(ParsedStudent s) {

        List<String> errors = new ArrayList<>();

        if (s.name == null || s.name.isEmpty())
            errors.add("Name cannot be empty");

        if (s.email == null || !s.email.contains("@"))
            errors.add("Invalid email");

        if (s.phone == null || !s.phone.matches("\\d+"))
            errors.add("Phone must contain digits only");

        if (!ALLOWED_PROGRAMS.contains(s.program))
            errors.add("Program not allowed");

        return errors;
    }
}