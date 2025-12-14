package full_stack_project_demo_10.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import full_stack_project_demo_10.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

}
