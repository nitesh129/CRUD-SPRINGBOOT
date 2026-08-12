package in.wizardarmy.crudspringboot.Repository;

import in.wizardarmy.crudspringboot.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
      // <> -> kiski repository and primary key ka type

  Optional<Student>findByIdAndDeletedIsFalse(Long id);

  List<Student> findByDeletedIsFalse();

}
