package studentregistrationsystems;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import studentregistrationsystems.model.Course;


@Configuration
@ComponentScan("studentregistrationsystems")
public class AppConfig {
    @Bean
    public Course CourseObject()
    {
        return new Course("Spring FrameWork");
    }
}
