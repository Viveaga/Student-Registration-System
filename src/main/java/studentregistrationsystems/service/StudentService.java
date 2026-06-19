package studentregistrationsystems.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import studentregistrationsystems.model.Student;
import studentregistrationsystems.repository.StudentRepository;


@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    @Autowired
    private NotificationService notificationService;

    public void StudentRegistration(Student student)
    {
        studentRepository.save(student);
        notificationService.Notifaction(student);
        System.out.println("Course Registered Succesfully");

    }

}
