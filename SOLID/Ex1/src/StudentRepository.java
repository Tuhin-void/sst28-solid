import java.util.List;

interface StudentRepository {
    void save(StudentRecord record);
    int count();
    List<StudentRecord> findAll();
}