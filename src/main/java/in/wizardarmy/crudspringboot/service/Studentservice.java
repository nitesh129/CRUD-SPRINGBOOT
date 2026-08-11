package in.wizardarmy.crudspringboot.service;

import in.wizardarmy.crudspringboot.Entity.Student;
import in.wizardarmy.crudspringboot.Repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        Student studentrespone =  studentRepository.save(studentreq);
        return studentrespone;
    }

    public Student getstudent(Long Id){
        Student studentrespone =  studentRepository.findById(Id).orElse(null);
        return studentrespone;
    }

    public List<Student> GetAllStudent(){
        return studentRepository.findAll();
    }


    public Student updatestudent(Long id, Student studentreq){
        Optional<Student> existingStudent = studentRepository.findById(id);
        if(existingStudent.isEmpty()){
            return null;
        }
        Student studenttosave = existingStudent.get();
        studenttosave.setName(studentreq.getName());
        studenttosave.setAge(studentreq.getAge());
        studenttosave.setEmail(studentreq.getEmail());
        studenttosave.setRollNo(studentreq.getRollNo());
        studenttosave.setSubject(studentreq.getSubject());
        return studentRepository.save(studenttosave);

    }

    public boolean delstudent(Long Id){
        if (studentRepository.existsById(Id)) {
            studentRepository.deleteById(Id);
            return true;
        }
        return false;
    }

}
