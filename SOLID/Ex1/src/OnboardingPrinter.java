import java.util.List;

class OnboardingPrinter {

    public void printHeader() {
        System.out.println("=== Student Onboarding ===");
    }

    public void printInput(String raw) {
        System.out.println("INPUT: " + raw);
    }

    public void printErrors(List<String> errors) {
        for (String e : errors) {
            System.out.println("ERROR: " + e);
        }
    }

    public void printSuccess(StudentRecord record, int totalCount) {
        System.out.println("OK: created student " + record.getId());
        System.out.println("Saved. Total students: " + totalCount);
        System.out.println("CONFIRMATION:");
        System.out.println(record);
        System.out.println();
    }

    public void printDbDump(List<StudentRecord> students) {

        System.out.println("-- DB DUMP --");
        System.out.println("| ID             | NAME | PROGRAM |");

        for (StudentRecord s : students) {
            System.out.printf("| %-14s | %-4s | %-7s |\n",
                    s.getId(),
                    s.getName(),
                    s.getProgram());
        }
    }
}