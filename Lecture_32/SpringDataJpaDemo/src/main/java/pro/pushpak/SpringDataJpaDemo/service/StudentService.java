package pro.pushpak.SpringDataJpaDemo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import pro.pushpak.SpringDataJpaDemo.model.Student;
import pro.pushpak.SpringDataJpaDemo.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public void createStudent(Student student){
        studentRepository.save(student);
    }

    public Student fetchStudentById(Long id){
        Optional<Student> res = studentRepository.findById(id);

        if(res.isEmpty()){
            return null;
        }

        return res.get();
    }

    //Sorting Example
    public List<Student> fetchAll(String name){

        Sort sort = Sort.by("age").descending();

        /**Sort sort1 = Sort.by("name").and(
                Sort.by("age").descending()
        );**/

        //pagination
        Pageable pageable = PageRequest.of(0,2);

        Page<Student> studentList = studentRepository.findAll(pageable);

        for (Student s : studentList){
            System.out.println(s);
        }

        return studentList.getContent();
    }

}
