class StudentParser {

    public ParsedStudent parse(String raw) {

        String[] parts = raw.split(";");
        String name = "";
        String email = "";
        String phone = "";
        String program = "";

        for (String part : parts) {
            String[] kv = part.split("=");
            if (kv.length != 2) continue;

            switch (kv[0]) {
                case "name": name = kv[1]; break;
                case "email": email = kv[1]; break;
                case "phone": phone = kv[1]; break;
                case "program": program = kv[1]; break;
            }
        }

        return new ParsedStudent(name, email, phone, program);
    }
}