package ra.edu.java.hwss0401.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.java.hwss0401.model.entity.StudentEnrollment;
@Repository
public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment,Long> {
}
