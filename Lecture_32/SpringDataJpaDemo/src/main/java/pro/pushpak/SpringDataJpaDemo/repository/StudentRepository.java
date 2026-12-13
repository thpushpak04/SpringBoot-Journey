package pro.pushpak.SpringDataJpaDemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.pushpak.SpringDataJpaDemo.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {


}
