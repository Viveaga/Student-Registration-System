package studentregistrationsystems.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import studentregistrationsystems.model.Student;

@Repository
public class StudentRepository {

    public void save(Student student)
    {
        System.out.println("The details of  id : "+student.getId()+" saved successfully");
    }
}
