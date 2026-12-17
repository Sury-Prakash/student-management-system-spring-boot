package in.strikes.crudSpringBootDemo.Controller;

import in.strikes.crudSpringBootDemo.Service.StudentService;
import in.strikes.crudSpringBootDemo.entity.Student;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final ResourcePatternResolver resourcePatternResolver;
    private StudentService studentService;

     public StudentController(StudentService studentService, ResourcePatternResolver resourcePatternResolver){
         this.studentService=studentService;
         this.resourcePatternResolver = resourcePatternResolver;
     }
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student studentRequestDto){
//        System.out.println("Inside student Controller");
       Student createStudent=studentService.createStudent(studentRequestDto);
//        System.out.println("Exiting student Controller");

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createStudent);
    }
    //read one student
    @GetMapping("/get/{id}")
    public ResponseEntity<Student>getStudent(@PathVariable Long id){
          Student studentResp = studentService.getStudent(id);

          if(studentResp == null){
              return ResponseEntity.notFound().build();
          }
          return ResponseEntity.ok(studentResp);

//          return ResponseEntity
//                  .status(HttpStatus.OK)
//                  .body(studentResp);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Student>>getAllStudent(){
        List<Student> studentList = studentService.getAllStudent();

        if(studentList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);

//          return ResponseEntity
//                  .status(HttpStatus.OK)
//                  .body(studentResp);
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                  @RequestBody Student studentReq){
         Student studentResp=studentService.updateStudent(id,studentReq);

         if(studentResp==null){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(studentResp);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
         Boolean isDeleted =studentService.deleteStudent(id);
         if(!isDeleted){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok("Record deleted");
    }


    @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@PathVariable Long id){
       Boolean isDeleted=studentService.deleteStudentSoftly(id);

       if(!isDeleted){
           return ResponseEntity.notFound().build();
       }
       return ResponseEntity.ok("Record deleted");
    }
}
