import java.util.*;

class FakeDb {

    private List<StudentRecord> students = new ArrayList<>();

    public void save(StudentRecord record) {
        students.add(record);
    }

    public int count() {
        return students.size();
    }

    public List<StudentRecord> findAll() {
        return students;
    }
}