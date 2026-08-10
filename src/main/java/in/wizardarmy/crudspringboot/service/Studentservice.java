package in.wizardarmy.crudspringboot.service;

import in.wizardarmy.crudspringboot.Entity.Student;
import in.wizardarmy.crudspringboot.Repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service // this annotation is used to describe that this class contain buisness logic
public class Studentservice {

    // 1-> End point listen
    // 2-> business logic
    // 3-> Interact with DB to store
    // 4-> respomse
    private StudentRepository studentRepository;

    public Studentservice(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student createstudent(Student studentreq){
        // Business logic for creating a student
        Student studentrespone =  studentRepository.savestudent(studentreq);
        return studentrespone;
    }


}
