public abstract class Exporter {

    public final ExportResult export(ExportRequest req) {

        if (req == null)
            throw new IllegalArgumentException("request cannot be null");

        if (req.title == null)
            throw new IllegalArgumentException("title cannot be null");

        String body = req.body == null ? "" : req.body;

        validate(req.title, body);

        return doExport(req.title, body);
    }

    protected void validate(String title, String body) {
        // default: no extra validation
    }

    protected abstract ExportResult doExport(String title, String body);
}