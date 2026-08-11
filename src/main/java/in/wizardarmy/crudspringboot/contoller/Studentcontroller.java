package in.wizardarmy.crudspringboot.contoller;


import in.wizardarmy.crudspringboot.Entity.Student;
import in.wizardarmy.crudspringboot.service.Studentservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
     @GetMapping("/get/{id}")
     public ResponseEntity<Student> getstudent(@PathVariable Long id){
         Student foundstudent = studentservice.getstudent(id);

         if(foundstudent == null){
             return  ResponseEntity.notFound().build(); // return 404 Not found
         }
         return ResponseEntity.ok(foundstudent);
     }

     @GetMapping("/getAll")
     public ResponseEntity<List<Student>> getAllstudents(){
         List<Student> studentsall = studentservice.GetAllStudent();
         return ResponseEntity.ok(studentsall);
     }


     @PutMapping("/update/{id}")
     public ResponseEntity<Student> updateStudent(@PathVariable Long id, @RequestBody Student studentDetails) {
         Student existingStudent = studentservice.updatestudent(id,studentDetails);
         if (existingStudent == null) {
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(existingStudent);
     }

     @DeleteMapping("/delete/{id}")
     public ResponseEntity<Boolean> deleteStudent(@PathVariable Long id) {
         boolean isdeleted = studentservice.delstudent(id);
         // Assuming you have a delete method in your repository
         // studentRepository.delete(existingStudent);
         if(!isdeleted){
             return ResponseEntity.notFound().build();
         }
         return ResponseEntity.ok(true);
     }

}
