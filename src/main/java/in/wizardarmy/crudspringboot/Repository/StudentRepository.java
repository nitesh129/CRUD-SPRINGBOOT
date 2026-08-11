package in.wizardarmy.crudspringboot.Repository;

import in.wizardarmy.crudspringboot.Entity.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentRepository {

    public Student savestudent(Student studentinfo) {
        // save to db
         Student s1 =  new Student();
         s1.setId(4);
         s1.setAge(23);
         s1.setName("MIkku");
         return s1;
    }
}
