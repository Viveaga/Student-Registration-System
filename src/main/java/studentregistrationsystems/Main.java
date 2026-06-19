package studentregistrationsystems;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import studentregistrationsystems.model.Course;
import studentregistrationsystems.model.Student;
import studentregistrationsystems.service.StudentService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext container=new AnnotationConfigApplicationContext(AppConfig.class);
        StudentService studentService=container.getBean(StudentService.class);
        Student s=new Student(1,"Viveaga");
        studentService.StudentRegistration(s);
        Course course=container.getBean(Course.class);
        System.out.println("The course name is "+course.getCourse());

    }
}