package in.wizardarmy.crudspringboot.contoller;


import in.wizardarmy.crudspringboot.Entity.Student;
import in.wizardarmy.crudspringboot.service.Studentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class Studentcontroller {

    private Studentservice studentservice;
//    @Autowired
    public Studentcontroller(Studentservice studentservice) {
        this.studentservice = studentservice;
    }

     @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {  // direct mapping kardega bsss Student ka object bana do
//         System.out.println(student.getName());  to check mapping
            Student createdstudent = studentservice.createstudent(student);
            return ResponseEntity.status(201).body(createdstudent);
     }

}
