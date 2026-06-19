package studentregistrationsystems.model;

import org.springframework.stereotype.Component;





public class Course {
    String coursename;
    public Course(String coursename)
    {
        this.coursename=coursename;
    }
    public String getCourse()
    {
        return coursename;
    }
}
