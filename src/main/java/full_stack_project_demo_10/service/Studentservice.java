package full_stack_project_demo_10.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import full_stack_project_demo_10.model.Student;
import full_stack_project_demo_10.repository.StudentRepository;

@Service
public class Studentservice {

    @Autowired
    private StudentRepository repo;

    public List<Student> getall() {
        return repo.findAll();
    }

    public Student save(Student s) {
        return repo.save(s);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Student getbyid(Long id) {
        return repo.findById(id).orElse(null);
    }
}
