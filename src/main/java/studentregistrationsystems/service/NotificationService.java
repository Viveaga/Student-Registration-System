package studentregistrationsystems.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import studentregistrationsystems.model.Student;


@Component
public class NotificationService {

    public void Notifaction(Student student)
    {
        System.out.println("Notification sent to : "+student.getName());
    }
}
