import java.util.List;

class FakeDbRepository implements StudentRepository {

    private FakeDb db;

    public FakeDbRepository(FakeDb db) {
        this.db = db;
    }

    public void save(StudentRecord record) {
        db.save(record);
    }

    public int count() {
        return db.count();
    }

    public List<StudentRecord> findAll() {
        return db.findAll();
    }
}