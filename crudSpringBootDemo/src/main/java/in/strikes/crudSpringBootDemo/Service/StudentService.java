package in.strikes.crudSpringBootDemo.Service;

import in.strikes.crudSpringBootDemo.entity.Student;
import in.strikes.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student student) {
         Student studentRequp = studentRepository.save(student);

        student.setDeleted(false);
        Student studentResp = studentRepository.save(studentRequp);

        return studentResp;

    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);
        if (studentResp.isPresent()) {
            return studentResp.get();
        }
        return null;
    }

    public List<Student> getAllStudent() {
      List<Student> studentList = studentRepository.findByDeletedIsFalse();
        return studentList;
    }

    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingstudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingstudent.isEmpty()) {
            return null;
        }
        Student studentToSave = existingstudent.get();
        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);
        if (!isStudent) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }
    public Boolean deleteStudentSoftly(Long id){
        //get
        //delete=1
        //save
       Optional<Student>existingStudent=
               studentRepository.findByIdAndDeletedIsFalse(id);

       if(existingStudent.isEmpty()){
           return  false;
       }
     Student studentToSave=existingStudent.get();

       studentToSave.setDeleted(true);
       studentRepository.save(studentToSave);
       return true;
    }
 }

