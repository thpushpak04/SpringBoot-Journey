package pro.pushpak.Student.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import pro.pushpak.Student.entity.Student;

@Repository
public interface StudentDataRepository extends JpaRepository<Student,Long> {

    Boolean existsByEmail(String email);
}
