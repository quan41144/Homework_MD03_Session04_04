package ra.edu.java.hwss0401.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.java.hwss0401.model.entity.Student;
@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
}
